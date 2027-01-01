.class Lcom/nvshen/chmp4/m$v;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/m;->u1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroid/widget/Spinner;

.field final synthetic c:Landroid/content/Context;

.field final synthetic d:Landroid/widget/Spinner;

.field final synthetic e:Landroid/widget/Spinner;

.field final synthetic f:Landroid/widget/Spinner;

.field final synthetic g:Landroid/widget/Spinner;

.field final synthetic h:Lcom/nvshen/chmp4/m;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x25

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/m;Landroid/widget/Spinner;Landroid/content/Context;Landroid/widget/Spinner;Landroid/widget/Spinner;Landroid/widget/Spinner;Landroid/widget/Spinner;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/m$v;->h:Lcom/nvshen/chmp4/m;

    iput-object p2, p0, Lcom/nvshen/chmp4/m$v;->b:Landroid/widget/Spinner;

    iput-object p3, p0, Lcom/nvshen/chmp4/m$v;->c:Landroid/content/Context;

    iput-object p4, p0, Lcom/nvshen/chmp4/m$v;->d:Landroid/widget/Spinner;

    iput-object p5, p0, Lcom/nvshen/chmp4/m$v;->e:Landroid/widget/Spinner;

    iput-object p6, p0, Lcom/nvshen/chmp4/m$v;->f:Landroid/widget/Spinner;

    iput-object p7, p0, Lcom/nvshen/chmp4/m$v;->g:Landroid/widget/Spinner;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 8

    iget-object p1, p0, Lcom/nvshen/chmp4/m$v;->b:Landroid/widget/Spinner;

    invoke-virtual {p1}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object p1

    const v0, 0x7f100092

    if-nez p1, :cond_19

    :goto_b
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object p1

    iget-object v1, p0, Lcom/nvshen/chmp4/m$v;->h:Lcom/nvshen/chmp4/m;

    invoke-virtual {v1, v0}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v0

    :goto_15
    invoke-virtual {p1, v0}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    return-void

    :cond_19
    iget-object p1, p0, Lcom/nvshen/chmp4/m$v;->b:Landroid/widget/Spinner;

    invoke-virtual {p1}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/nvshen/chmp4/d;->W(Ljava/lang/String;)V

    sget-object v1, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "mp4 file "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x5

    if-ge v1, v2, :cond_53

    sget-object p1, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    const-string/jumbo v1, "target path null;"

    invoke-static {p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto/32 :goto_b

    :cond_53
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/nvshen/chmp4/d;->j(Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_8d

    if-ne v0, v2, :cond_7c

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    iget-object v3, p0, Lcom/nvshen/chmp4/m$v;->c:Landroid/content/Context;

    const v4, 0x7f100035

    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v1

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    goto/32 :goto_8c

    :cond_7c
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object p1

    iget-object v0, p0, Lcom/nvshen/chmp4/m$v;->c:Landroid/content/Context;

    const v1, 0x7f100033

    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/nvshen/chmp4/d;->Y(Ljava/lang/String;)V

    :goto_8c
    return-void

    :cond_8d
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, Lcom/nvshen/chmp4/m$v;->d:Landroid/widget/Spinner;

    invoke-virtual {v4}, Landroid/widget/Spinner;->getSelectedItemPosition()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v4, ""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/nvshen/chmp4/d;->U(Ljava/lang/String;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lcom/nvshen/chmp4/m$v;->e:Landroid/widget/Spinner;

    invoke-virtual {v5}, Landroid/widget/Spinner;->getSelectedItemPosition()I

    move-result v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/nvshen/chmp4/d;->T(Ljava/lang/String;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p0, Lcom/nvshen/chmp4/m$v;->f:Landroid/widget/Spinner;

    invoke-virtual {v5}, Landroid/widget/Spinner;->getSelectedItemPosition()I

    move-result v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lcom/nvshen/chmp4/d;->V(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/nvshen/chmp4/m$v;->g:Landroid/widget/Spinner;

    invoke-virtual {v0}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string/jumbo v3, "640x480"

    if-nez v0, :cond_f2

    move-object v0, v3

    :cond_f2
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v4

    invoke-virtual {v4, v0}, Lcom/nvshen/chmp4/d;->X(Ljava/lang/String;)V

    const-string/jumbo v4, " "

    invoke-virtual {v0, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    aget-object v0, v0, v1

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_10b

    goto/32 :goto_10c

    :cond_10b
    move-object v3, v0

    :goto_10c
    const-string/jumbo v0, "x"

    invoke-virtual {v3, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v3

    aget-object v1, v0, v1

    const-string/jumbo v4, "CHMP4WIDTH"

    invoke-virtual {v3, v4, v1}, Lcom/nvshen/chmp4/d;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    aget-object v0, v0, v2

    const-string/jumbo v3, "CHMP4HEIGHT"

    invoke-virtual {v1, v3, v0}, Lcom/nvshen/chmp4/d;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    const-string/jumbo v1, "CHMP4PREVIEWFORMAT"

    const-string/jumbo v3, "yuv420sp"

    invoke-virtual {v0, v1, v3}, Lcom/nvshen/chmp4/d;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object v0

    iget-object v1, p0, Lcom/nvshen/chmp4/m$v;->d:Landroid/widget/Spinner;

    invoke-virtual {v1}, Landroid/widget/Spinner;->getSelectedItem()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/k;->i(I)I

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/nvshen/chmp4/k;->g(Ljava/lang/String;)Ljava/lang/String;

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object p1

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->w()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/nvshen/chmp4/k;->h(Ljava/lang/String;)Ljava/lang/String;

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object p1

    invoke-virtual {p1, v2}, Lcom/nvshen/chmp4/k;->k(I)Ljava/lang/String;

    move-result-object p1

    sget-object v0, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "button_start_player "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    if-eqz p1, :cond_18c

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_18b

    goto/32 :goto_18c

    :cond_18b
    return-void

    :cond_18c
    :goto_18c
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object p1

    iget-object v0, p0, Lcom/nvshen/chmp4/m$v;->h:Lcom/nvshen/chmp4/m;

    const v1, 0x7f100037

    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v0

    goto/32 :goto_15
.end method
