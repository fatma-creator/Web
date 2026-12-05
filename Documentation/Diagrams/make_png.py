import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.patches import FancyBboxPatch

fig, ax = plt.subplots(figsize=(13, 7))
ax.set_xlim(0, 13); ax.set_ylim(0, 7); ax.axis("off")

def box(x, y, w, h, text, fc):
    ax.add_patch(FancyBboxPatch((x, y), w, h, boxstyle="round,pad=0.05", fc=fc, ec="#1F2937", lw=1.4))
    ax.text(x + w/2, y + h/2, text, ha="center", va="center", fontsize=10, weight="bold", color="#111827")

def arrow(a, b, style="-", color="#1F2937", label=None):
    ax.annotate("", xy=b, xytext=a, arrowprops=dict(arrowstyle="->", lw=1.4, color=color, linestyle=style))
    if label:
        ax.text((a[0]+b[0])/2, (a[1]+b[1])/2 + 0.12, label, ha="center", fontsize=8, color=color)

box(0.3, 3.1, 1.9, 0.9, "Frontend\nAngular", "#DBEAFE")
box(3.2, 3.1, 2.0, 0.9, "API Gateway\n:9000", "#FDE68A")
box(7.0, 5.6, 2.4, 0.9, "Candidat :8081\nH2", "#BBF7D0")
box(7.0, 4.3, 2.4, 0.9, "Job :8082\nMySQL", "#BBF7D0")
box(7.0, 3.0, 2.4, 0.9, "Candidature :8085\nMySQL", "#BBF7D0")
box(7.0, 1.7, 2.4, 0.9, "Meeting :8083\nNode.js", "#FBCFE8")
box(7.0, 0.4, 2.4, 0.9, "Notification :8084\nPython", "#FBCFE8")
box(10.6, 3.0, 2.0, 0.9, "Eureka\n:8761", "#E9D5FF")
box(10.6, 5.0, 2.0, 0.9, "RabbitMQ\njobQueue", "#FED7AA")

arrow((2.2, 3.55), (3.2, 3.55))
for y in (6.05, 4.75, 3.45, 2.15, 0.85):
    arrow((5.2, 3.55), (7.0, y))
arrow((8.2, 5.6), (8.2, 5.2), style="--", color="#2563EB", label="")
ax.text(8.35, 5.38, "Feign", fontsize=8, color="#2563EB")
arrow((9.4, 4.75), (10.6, 5.35), color="#EA580C")
arrow((10.6, 5.6), (9.4, 6.05), color="#EA580C")
ax.text(10.0, 5.95, "consume", fontsize=8, color="#EA580C")
ax.text(9.7, 4.55, "publish", fontsize=8, color="#EA580C")
for y in (6.05, 4.75, 3.45, 2.15, 0.85):
    arrow((9.4, y), (10.6, 3.45), style=":", color="#7C3AED")
ax.text(11.6, 2.45, "enregistrement\n(register)", fontsize=8, color="#7C3AED", ha="center")
ax.set_title("JobBoard – Architecture globale", fontsize=14, weight="bold")
plt.savefig("architecture.png", dpi=170, bbox_inches="tight")
