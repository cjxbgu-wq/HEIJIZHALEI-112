.class Lcom/nvshen/chmp4/j;
.super Ljava/lang/Object;

# interfaces
.implements Ln2/e$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ln2/e$a<",
        "Landroid/widget/Button;",
        ">;"
    }
.end annotation


# instance fields
.field private a:Ln2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln2/e$a<",
            "Landroid/widget/Button;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0xd

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln2/e$a<",
            "Landroid/widget/Button;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/nvshen/chmp4/j;->a:Ln2/e$a;

    iput-object p3, p0, Lcom/nvshen/chmp4/j;->b:Ljava/lang/String;

    iput-object p2, p0, Lcom/nvshen/chmp4/j;->c:Ljava/lang/String;

    return-void
.end method

.method static synthetic b(Lcom/nvshen/chmp4/j;)Ln2/e$a;
    .registers 1

    iget-object p0, p0, Lcom/nvshen/chmp4/j;->a:Ln2/e$a;

    return-object p0
.end method


# virtual methods
.method public bridge synthetic a(Ln2/e;Landroid/view/View;)V
    .registers 3

    check-cast p2, Landroid/widget/Button;

    invoke-virtual {p0, p1, p2}, Lcom/nvshen/chmp4/j;->c(Ln2/e;Landroid/widget/Button;)V

    return-void
.end method

.method public c(Ln2/e;Landroid/widget/Button;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ln2/e<",
            "*>;",
            "Landroid/widget/Button;",
            ")V"
        }
    .end annotation

    sget-object p1, Lcom/nvshen/chmp4/m;->c0:Ln2/e;

    invoke-virtual {p1}, Ln2/e;->g()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Application;

    iget-object v0, p0, Lcom/nvshen/chmp4/j;->c:Ljava/lang/String;

    iget-object v1, p0, Lcom/nvshen/chmp4/j;->b:Ljava/lang/String;

    new-instance v2, Lcom/nvshen/chmp4/j$a;

    invoke-direct {v2, p0, p2}, Lcom/nvshen/chmp4/j$a;-><init>(Lcom/nvshen/chmp4/j;Landroid/widget/Button;)V

    invoke-static {p1, v0, v1, v2}, Lcom/nvshen/chmp4/m;->z1(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ln2/e$a;)V

    return-void
.end method
