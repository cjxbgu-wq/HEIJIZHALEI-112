.class Lcom/nvshen/chmp4/m$h;
.super Ljava/lang/Object;

# interfaces
.implements Ln2/e$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/m;->y1(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ln2/e$a<",
        "Landroid/widget/Button;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Landroid/app/Application;

.field final synthetic b:Landroid/app/Activity;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x6

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/app/Application;Landroid/app/Activity;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/m$h;->a:Landroid/app/Application;

    iput-object p2, p0, Lcom/nvshen/chmp4/m$h;->b:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ln2/e;Landroid/view/View;)V
    .registers 3

    check-cast p2, Landroid/widget/Button;

    invoke-virtual {p0, p1, p2}, Lcom/nvshen/chmp4/m$h;->b(Ln2/e;Landroid/widget/Button;)V

    return-void
.end method

.method public b(Ln2/e;Landroid/widget/Button;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln2/e<",
            "*>;",
            "Landroid/widget/Button;",
            ")V"
        }
    .end annotation

    invoke-virtual {p1}, Ln2/e;->g()Landroid/content/Context;

    move-result-object p1

    new-instance p2, Ln2/e;

    iget-object v0, p0, Lcom/nvshen/chmp4/m$h;->a:Landroid/app/Application;

    invoke-direct {p2, v0}, Ln2/e;-><init>(Landroid/app/Application;)V

    const v0, 0x7f0c0068

    invoke-virtual {p2, v0}, Ln2/e;->u(I)Ln2/e;

    move-result-object p2

    const/4 v0, 0x5

    invoke-virtual {p2, v0}, Ln2/e;->F(I)Ln2/e;

    move-result-object p2

    const/16 v0, 0x11

    invoke-virtual {p2, v0}, Ln2/e;->y(I)Ln2/e;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Ln2/e;->E(Z)Ln2/e;

    move-result-object p2

    const v0, 0x3e4ccccd    # 0.2f

    invoke-virtual {p2, v0}, Ln2/e;->t(F)Ln2/e;

    move-result-object p2

    new-instance v0, Lcom/nvshen/chmp4/m$h$b;

    invoke-direct {v0, p0}, Lcom/nvshen/chmp4/m$h$b;-><init>(Lcom/nvshen/chmp4/m$h;)V

    const v1, 0x7f0900af

    invoke-virtual {p2, v1, v0}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object p2

    new-instance v0, Lcom/nvshen/chmp4/m$h$a;

    invoke-direct {v0, p0, p1}, Lcom/nvshen/chmp4/m$h$a;-><init>(Lcom/nvshen/chmp4/m$h;Landroid/content/Context;)V

    const p1, 0x7f0900b0

    invoke-virtual {p2, p1, v0}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object p1

    invoke-virtual {p1}, Ln2/e;->K()V

    return-void
.end method
