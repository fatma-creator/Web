const express = require('express');
const { Eureka } = require('eureka-js-client');
const pkg = require('./package.json');

const PORT = parseInt(process.env.PORT || '8083', 10);
const HOST = 'localhost';
const app = express();

app.get('/api/meetings/hello', (req, res) => res.json({ message: 'Hello from Meeting', port: PORT }));
app.get('/health', (req, res) => res.status(200).json({ status: 'UP' }));
app.get('/info', (req, res) => res.json({ name: pkg.name, version: pkg.version }));

const client = new Eureka({
  instance: {
    app: 'MEETING',
    instanceId: `meeting:${PORT}`,
    hostName: HOST,
    ipAddr: '127.0.0.1',
    port: { '$': PORT, '@enabled': true },
    vipAddress: 'meeting',
    statusPageUrl: `http://${HOST}:${PORT}/info`,
    healthCheckUrl: `http://${HOST}:${PORT}/health`,
    homePageUrl: `http://${HOST}:${PORT}/`,
    dataCenterInfo: { '@class': 'com.netflix.appinfo.InstanceInfo$DefaultDataCenterInfo', name: 'MyOwn' },
  },
  eureka: { host: 'localhost', port: 8761, servicePath: '/eureka/apps/' },
});

app.listen(PORT, () => {
  console.log(`Meeting sur le port ${PORT}`);
  client.start((err) => console.log(err ? `Eureka: ${err}` : 'Enregistré dans Eureka'));
});

process.on('SIGINT', () => client.stop(() => process.exit(0)));
