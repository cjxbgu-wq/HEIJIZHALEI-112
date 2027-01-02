.class Lcom/nvshen/chmp4/m$q$a;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/m$q;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:Landroid/widget/TextView;

.field final synthetic d:Lcom/nvshen/chmp4/m$q;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x2e

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/m$q;ILandroid/widget/TextView;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/m$q$a;->d:Lcom/nvshen/chmp4/m$q;

    iput p2, p0, Lcom/nvshen/chmp4/m$q$a;->b:I

    iput-object p3, p0, Lcom/nvshen/chmp4/m$q$a;->c:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    iget v0, p0, Lcom/nvshen/chmp4/m$q$a;->b:I

    const/16 v1, 0xc8

    if-eq v0, v1, :cond_19

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    iget-object v1, p0, Lcom/nvshen/chmp4/m$q$a;->d:Lcom/nvshen/chmp4/m$q;

    iget-object v1, v1, Lcom/nvshen/chmp4/m$q;->d:Lcom/nvshen/chmp4/m;

    const v2, 0x7f100093

    :goto_11
    invoke-virtual {v1, v2}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    return-void

    :cond_19
    iget-object v0, p0, Lcom/nvshen/chmp4/m$q$a;->c:Landroid/widget/TextView;

    const v1, -0xff0100

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    new-instance v0, Ljava/util/Date;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/nvshen/chmp4/d;->v()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string/jumbo v2, "yyyy-MM-dd HH:mm"

    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/nvshen/chmp4/m$q$a;->c:Landroid/widget/TextView;

    iget-object v2, p0, Lcom/nvshen/chmp4/m$q$a;->d:Lcom/nvshen/chmp4/m$q;

    iget-object v2, v2, Lcom/nvshen/chmp4/m$q;->d:Lcom/nvshen/chmp4/m;

    const v3, 0x7f100094

    invoke-virtual {v2, v3}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    iget-object v1, p0, Lcom/nvshen/chmp4/m$q$a;->d:Lcom/nvshen/chmp4/m$q;

    iget-object v1, v1, Lcom/nvshen/chmp4/m$q;->d:Lcom/nvshen/chmp4/m;

    const v2, 0x7f100091

    goto/32 :goto_11
.end method
