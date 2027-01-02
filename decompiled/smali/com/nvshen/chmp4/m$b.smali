.class Lcom/nvshen/chmp4/m$b;
.super Ljava/lang/Object;

# interfaces
.implements Lj2/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/m;->s1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/app/Activity;

.field final synthetic b:Lcom/nvshen/chmp4/m;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x21

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/m;Landroid/app/Activity;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/m$b;->b:Lcom/nvshen/chmp4/m;

    iput-object p2, p0, Lcom/nvshen/chmp4/m$b;->a:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;Z)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    iget-object p1, p0, Lcom/nvshen/chmp4/m$b;->a:Landroid/app/Activity;

    invoke-static {p1}, Lcom/nvshen/chmp4/m;->y1(Landroid/app/Activity;)V

    return-void
.end method

.method public b(Ljava/util/List;Z)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    new-instance p1, Ln2/e;

    iget-object p2, p0, Lcom/nvshen/chmp4/m$b;->a:Landroid/app/Activity;

    invoke-direct {p1, p2}, Ln2/e;-><init>(Landroid/app/Activity;)V

    const/16 p2, 0x3e8

    invoke-virtual {p1, p2}, Ln2/e;->x(I)Ln2/e;

    move-result-object p1

    const p2, 0x7f0c0067

    invoke-virtual {p1, p2}, Ln2/e;->u(I)Ln2/e;

    move-result-object p1

    const p2, 0x1020006

    const v0, 0x7f08006f

    invoke-virtual {p1, p2, v0}, Ln2/e;->z(II)Ln2/e;

    move-result-object p1

    iget-object p2, p0, Lcom/nvshen/chmp4/m$b;->b:Lcom/nvshen/chmp4/m;

    const v0, 0x7f100083

    invoke-virtual {p2, v0}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object p2

    const v0, 0x102000b

    invoke-virtual {p1, v0, p2}, Ln2/e;->H(ILjava/lang/CharSequence;)Ln2/e;

    move-result-object p1

    invoke-virtual {p1}, Ln2/e;->K()V

    return-void
.end method
