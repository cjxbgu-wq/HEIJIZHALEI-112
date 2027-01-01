.class public Lcom/nvshen/chmp4/m;
.super Landroidx/fragment/app/Fragment;


# static fields
.field public static b0:Ljava/lang/String; = "SettingsFragment"

.field public static c0:Ln2/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln2/e<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field Z:Landroid/os/Handler;

.field a0:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0xc

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/nvshen/chmp4/m;->Z:Landroid/os/Handler;

    new-instance v0, Lcom/nvshen/chmp4/m$k;

    invoke-direct {v0, p0}, Lcom/nvshen/chmp4/m$k;-><init>(Lcom/nvshen/chmp4/m;)V

    iput-object v0, p0, Lcom/nvshen/chmp4/m;->a0:Ljava/lang/Runnable;

    return-void
.end method

.method public static synthetic o1(Lcom/nvshen/chmp4/m;Landroid/view/View;)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/nvshen/chmp4/m;->v1(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic p1(Lcom/nvshen/chmp4/m;Landroid/widget/TextView;)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/nvshen/chmp4/m;->w1(Landroid/widget/TextView;)V

    return-void
.end method

.method public static q1(Landroid/content/Context;)Z
    .registers 4

    const-string/jumbo v0, "android.permission.CAMERA"

    invoke-static {p0, v0}, Lo/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_1f

    const-string/jumbo v1, "checkCameraPermissions"

    const-string/jumbo v2, "No Camera Permissions"

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    check-cast p0, Landroid/app/Activity;

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x64

    invoke-static {p0, v0, v1}, Ln/a;->h(Landroid/app/Activity;[Ljava/lang/String;I)V

    const/4 p0, 0x0

    return p0

    :cond_1f
    const/4 p0, 0x1

    return p0
.end method

.method private synthetic v1(Landroid/view/View;)V
    .registers 2

    invoke-virtual {p0, p1}, Lcom/nvshen/chmp4/m;->C1(Landroid/view/View;)V

    return-void
.end method

.method private synthetic w1(Landroid/widget/TextView;)V
    .registers 9

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->v()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v2, v0, v2

    const/high16 v3, -0x10000

    if-gtz v2, :cond_1c

    const v0, 0x7f100097

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    :cond_16
    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setTextColor(I)V

    goto/32 :goto_81

    :cond_1c
    new-instance v2, Ljava/util/Date;

    invoke-direct {v2, v0, v1}, Ljava/util/Date;-><init>(J)V

    new-instance v4, Ljava/text/SimpleDateFormat;

    const-string/jumbo v5, "yyyy-MM-dd HH:mm"

    invoke-direct {v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v2

    const v4, 0x7f100094

    invoke-virtual {p0, v4}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    new-array v5, v5, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v2, v5, v6

    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    sget-object v2, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v5, "expiredTime:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v2, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v5, "current:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    cmp-long v0, v0, v4

    if-lez v0, :cond_16

    const v0, -0xff0100

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    :goto_81
    return-void
.end method

.method public static y1(Landroid/app/Activity;)V
    .registers 13

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/m$e;

    invoke-direct {v1}, Lcom/nvshen/chmp4/m$e;-><init>()V

    new-instance v2, Lcom/nvshen/chmp4/m$f;

    invoke-direct {v2, p0}, Lcom/nvshen/chmp4/m$f;-><init>(Landroid/app/Activity;)V

    new-instance v3, Lcom/nvshen/chmp4/m$g;

    invoke-direct {v3, p0}, Lcom/nvshen/chmp4/m$g;-><init>(Landroid/app/Activity;)V

    new-instance v4, Lcom/nvshen/chmp4/m$h;

    invoke-direct {v4, v0, p0}, Lcom/nvshen/chmp4/m$h;-><init>(Landroid/app/Application;Landroid/app/Activity;)V

    new-instance v5, Lcom/nvshen/chmp4/m$i;

    invoke-direct {v5, p0}, Lcom/nvshen/chmp4/m$i;-><init>(Landroid/app/Activity;)V

    new-instance v6, Lcom/nvshen/chmp4/m$j;

    invoke-direct {v6, p0}, Lcom/nvshen/chmp4/m$j;-><init>(Landroid/app/Activity;)V

    new-instance v7, Lcom/nvshen/chmp4/m$l;

    invoke-direct {v7, p0}, Lcom/nvshen/chmp4/m$l;-><init>(Landroid/app/Activity;)V

    new-instance v8, Lcom/nvshen/chmp4/m$m;

    invoke-direct {v8}, Lcom/nvshen/chmp4/m$m;-><init>()V

    const v9, 0x7f100044

    invoke-virtual {p0, v9}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ln2/e;

    invoke-direct {v10, v0}, Ln2/e;-><init>(Landroid/app/Application;)V

    const v0, 0x7f0c0069

    invoke-virtual {v10, v0}, Ln2/e;->u(I)Ln2/e;

    move-result-object v0

    const v10, 0x800055

    invoke-virtual {v0, v10}, Ln2/e;->y(I)Ln2/e;

    move-result-object v0

    const/16 v10, 0x190

    invoke-virtual {v0, v10}, Ln2/e;->J(I)Ln2/e;

    move-result-object v0

    new-instance v10, Lo2/g;

    const/4 v11, 0x0

    invoke-direct {v10, v11}, Lo2/g;-><init>(I)V

    invoke-virtual {v0, v10}, Ln2/e;->w(Lo2/d;)Ln2/e;

    move-result-object v0

    new-instance v10, Lcom/nvshen/chmp4/m$n;

    invoke-direct {v10}, Lcom/nvshen/chmp4/m$n;-><init>()V

    const v11, 0x1020006

    invoke-virtual {v0, v11, v10}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v10, 0x7f0900a2

    invoke-virtual {v0, v10, v4}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v4, 0x7f09009b

    invoke-virtual {v0, v4, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v4, 0x7f09009c

    invoke-virtual {v0, v4, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v4, 0x7f09009d

    invoke-virtual {v0, v4, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v4, 0x7f09009e

    invoke-virtual {v0, v4, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v4, 0x7f09009f

    invoke-virtual {v0, v4, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    const v4, 0x7f0900a0

    invoke-virtual {v0, v4, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v4, 0x7f10003f

    invoke-virtual {p0, v4}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v2, v9, v4}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900aa

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f10003d

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v3, v9, v2}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900a8

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f100045

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v3, v9, v2}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900ae

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f10003e

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v5, v9, v2}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900a9

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f100041

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v5, v9, v2}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900ac

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f100042

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v6, v9, v2}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900ab

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f100043

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v7, v9, v2}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const v2, 0x7f0900ad

    invoke-virtual {v0, v2, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/j;

    const v2, 0x7f10003c

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, v8, v9, p0}, Lcom/nvshen/chmp4/j;-><init>(Ln2/e$a;Ljava/lang/String;Ljava/lang/String;)V

    const p0, 0x7f0900a1

    invoke-virtual {v0, p0, v1}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object p0

    sput-object p0, Lcom/nvshen/chmp4/m;->c0:Ln2/e;

    invoke-virtual {p0}, Ln2/e;->K()V

    return-void
.end method

.method static z1(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ln2/e$a;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Application;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ln2/e$a<",
            "Landroid/widget/Button;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Ln2/e;

    invoke-direct {v0, p0}, Ln2/e;-><init>(Landroid/app/Application;)V

    const p0, 0x7f0c0066

    invoke-virtual {v0, p0}, Ln2/e;->u(I)Ln2/e;

    move-result-object p0

    const/16 v0, 0x11

    invoke-virtual {p0, v0}, Ln2/e;->y(I)Ln2/e;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ln2/e;->E(Z)Ln2/e;

    move-result-object p0

    const v0, 0x3f333333    # 0.7f

    invoke-virtual {p0, v0}, Ln2/e;->t(F)Ln2/e;

    move-result-object p0

    new-instance v0, Lcom/nvshen/chmp4/m$d;

    invoke-direct {v0}, Lcom/nvshen/chmp4/m$d;-><init>()V

    const v1, 0x7f090097

    invoke-virtual {p0, v1, v0}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object p0

    new-instance v0, Lcom/nvshen/chmp4/m$c;

    invoke-direct {v0, p3}, Lcom/nvshen/chmp4/m$c;-><init>(Ln2/e$a;)V

    const p3, 0x7f090098

    invoke-virtual {p0, p3, v0}, Ln2/e;->C(ILn2/e$a;)Ln2/e;

    move-result-object p0

    const p3, 0x7f090099

    invoke-virtual {p0, p3}, Ln2/e;->f(I)Landroid/view/View;

    move-result-object p3

    check-cast p3, Landroid/widget/TextView;

    const v0, 0x7f09009a

    invoke-virtual {p0, v0}, Ln2/e;->f(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, Ln2/e;->K()V

    return-void
.end method


# virtual methods
.method public A1()V
    .registers 5

    new-instance v0, Lr2/d;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->p()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lr2/d;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->K()Landroid/view/View;

    move-result-object v1

    const v2, 0x7f090057

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getWidth()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v0, v3

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getHeight()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    const-string/jumbo v1, "%dx%d"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "checkCameraPermissions"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public B1()V
    .registers 3

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->K()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f090057

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Landroid/widget/FrameLayout;->removeAllViews()V

    :cond_12
    return-void
.end method

.method public C1(Landroid/view/View;)V
    .registers 5

    const-string/jumbo v0, "TAG"

    const-string/jumbo v1, "updateCDkeyTime"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    if-nez p1, :cond_f

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->K()Landroid/view/View;

    move-result-object p1

    :cond_f
    if-nez p1, :cond_12

    return-void

    :cond_12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->i()Landroidx/fragment/app/d;

    move-result-object v1

    const v2, 0x7f090059

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    const-string/jumbo v2, "updateCDkeyTime2"

    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lr2/l;

    invoke-direct {v0, p0, p1}, Lr2/l;-><init>(Lcom/nvshen/chmp4/m;Landroid/widget/TextView;)V

    invoke-virtual {v1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public d0(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .registers 6

    const p3, 0x7f0c0032

    const/4 v0, 0x0

    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/nvshen/chmp4/m;->u1(Landroid/view/View;)V

    iget-object p2, p0, Lcom/nvshen/chmp4/m;->Z:Landroid/os/Handler;

    iget-object p3, p0, Lcom/nvshen/chmp4/m;->a0:Ljava/lang/Runnable;

    const-wide/16 v0, 0x3e8

    invoke-virtual {p2, p3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-object p1
.end method

.method public r1()V
    .registers 11

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->K()Landroid/view/View;

    move-result-object v0

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/nvshen/chmp4/k;->d()I

    move-result v1

    const v2, 0x7f09014f

    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    const v3, 0x7f090150

    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/TextView;

    const v4, 0x7f090052

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/Button;

    const v5, 0x7f090053

    invoke-virtual {v0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    and-int/lit16 v5, v1, 0xff

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_3a

    move v5, v6

    goto/32 :goto_3b

    :cond_3a
    move v5, v7

    :goto_3b
    const v8, 0xff00

    and-int/2addr v1, v8

    if-eqz v1, :cond_45

    move v1, v6

    goto/32 :goto_46

    :cond_45
    move v1, v7

    :goto_46
    const v8, -0xff0100

    const/high16 v9, -0x10000

    if-eqz v5, :cond_5f

    const v5, 0x7f10009c

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(I)V

    invoke-virtual {v2, v8}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v4, v7}, Landroid/widget/Button;->setEnabled(Z)V

    invoke-virtual {v0, v6}, Landroid/widget/Button;->setEnabled(Z)V

    goto/32 :goto_6e

    :cond_5f
    const v5, 0x7f10009b

    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setText(I)V

    invoke-virtual {v2, v9}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v4, v6}, Landroid/widget/Button;->setEnabled(Z)V

    invoke-virtual {v0, v7}, Landroid/widget/Button;->setEnabled(Z)V

    :goto_6e
    if-eqz v1, :cond_7f

    const v1, 0x7f100099

    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(I)V

    invoke-virtual {v3, v8}, Landroid/widget/TextView;->setTextColor(I)V

    invoke-virtual {v0, v7}, Landroid/widget/Button;->setEnabled(Z)V

    goto/32 :goto_88

    :cond_7f
    const v0, 0x7f10009a

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(I)V

    invoke-virtual {v3, v9}, Landroid/widget/TextView;->setTextColor(I)V

    :goto_88
    return-void
.end method

.method public s1()V
    .registers 4

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->i()Landroidx/fragment/app/d;

    move-result-object v0

    invoke-static {p0}, Lj2/e0;->g(Landroidx/fragment/app/Fragment;)Lj2/e0;

    move-result-object v1

    const-string/jumbo v2, "android.permission.SYSTEM_ALERT_WINDOW"

    filled-new-array {v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lj2/e0;->d([Ljava/lang/String;)Lj2/e0;

    move-result-object v1

    new-instance v2, Lcom/nvshen/chmp4/m$b;

    invoke-direct {v2, p0, v0}, Lcom/nvshen/chmp4/m$b;-><init>(Lcom/nvshen/chmp4/m;Landroid/app/Activity;)V

    invoke-virtual {v1, v2}, Lj2/e0;->e(Lj2/h;)V

    return-void
.end method

.method public t1(Landroid/content/Context;)Ljava/lang/String;
    .registers 4

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    :try_start_4
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_f
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_4 .. :try_end_f} :catch_12

    goto/32 :goto_19

    :catch_12
    move-exception p1

    invoke-virtual {p1}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    const-string/jumbo p1, ""

    :goto_19
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo p1, "."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object p1

    invoke-virtual {p1}, Lcom/nvshen/chmp4/d;->q()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public u1(Landroid/view/View;)V
    .registers 16

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->p()Landroid/content/Context;

    move-result-object v3

    invoke-static {}, Ls2/b;->J()Ls2/b;

    move-result-object v0

    const v1, 0x7f090071

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    const v2, 0x7f10002f

    invoke-virtual {p0, v2}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x1

    new-array v5, v4, [Ljava/lang/Object;

    invoke-virtual {p0, v3}, Lcom/nvshen/chmp4/m;->t1(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    invoke-static {v2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v1, 0x7f090132

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Landroid/widget/Spinner;

    new-instance v1, Landroid/widget/ArrayAdapter;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->p()Landroid/content/Context;

    move-result-object v5

    const v6, 0x1090012

    invoke-direct {v1, v5, v6}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v2, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    invoke-virtual {v0}, Ls2/b;->M()Z

    move-result v0

    const v5, 0x7f1000a3

    if-eqz v0, :cond_59

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v8

    invoke-virtual {v8}, Lcom/nvshen/chmp4/d;->m()Ljava/util/List;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/ArrayAdapter;->addAll(Ljava/util/Collection;)V

    goto/32 :goto_60

    :cond_59
    invoke-virtual {p0, v5}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v8}, Landroid/widget/ArrayAdapter;->add(Ljava/lang/Object;)V

    :goto_60
    const v1, 0x7f0900ba

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v8, v1

    check-cast v8, Landroid/widget/Spinner;

    const v1, 0x7f090109

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v9, v1

    check-cast v9, Landroid/widget/Spinner;

    const v1, 0x7f090096

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v10, v1

    check-cast v10, Landroid/widget/Spinner;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/nvshen/chmp4/d;->z()I

    move-result v1

    invoke-virtual {v8, v1}, Landroid/widget/Spinner;->setSelection(I)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/nvshen/chmp4/d;->D()I

    move-result v1

    invoke-virtual {v9, v1}, Landroid/widget/Spinner;->setSelection(I)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/nvshen/chmp4/d;->y()I

    move-result v1

    invoke-virtual {v10, v1}, Landroid/widget/Spinner;->setSelection(I)V

    const v1, 0x7f09016c

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    move-object v11, v1

    check-cast v11, Landroid/widget/Spinner;

    new-instance v1, Landroid/widget/ArrayAdapter;

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->p()Landroid/content/Context;

    move-result-object v12

    invoke-direct {v1, v12, v6}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v11, v1}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v6

    invoke-virtual {v6}, Lcom/nvshen/chmp4/d;->G()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->p()Landroid/content/Context;

    move-result-object v12

    invoke-static {v12}, Lr2/d;->b(Landroid/content/Context;)Ljava/util/List;

    move-result-object v12

    invoke-virtual {v1, v12}, Landroid/widget/ArrayAdapter;->addAll(Ljava/util/Collection;)V

    if-eqz v6, :cond_d3

    invoke-interface {v12, v6}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v1

    if-lez v1, :cond_d3

    invoke-virtual {v11, v1}, Landroid/widget/Spinner;->setSelection(I)V

    :cond_d3
    const v1, 0x7f090052

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setEnabled(Z)V

    new-instance v0, Lcom/nvshen/chmp4/m$o;

    invoke-direct {v0, p0}, Lcom/nvshen/chmp4/m$o;-><init>(Lcom/nvshen/chmp4/m;)V

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f090059

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    sget-object v6, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    new-instance v12, Lcom/nvshen/chmp4/l;

    invoke-direct {v12, p0, p1}, Lcom/nvshen/chmp4/l;-><init>(Lcom/nvshen/chmp4/m;Landroid/view/View;)V

    invoke-virtual {v1, v6, v12}, Lcom/nvshen/chmp4/d;->g(Ljava/lang/String;Lcom/nvshen/chmp4/d$g;)V

    invoke-virtual {p0, p1}, Lcom/nvshen/chmp4/m;->C1(Landroid/view/View;)V

    const v1, 0x7f090051

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    new-instance v6, Lcom/nvshen/chmp4/m$p;

    invoke-direct {v6, p0}, Lcom/nvshen/chmp4/m$p;-><init>(Lcom/nvshen/chmp4/m;)V

    invoke-virtual {v1, v6}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f09007d

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    const v6, 0x7f090104

    invoke-virtual {p1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/ImageView;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v12

    invoke-virtual {v12}, Lcom/nvshen/chmp4/d;->s()Ljava/lang/String;

    move-result-object v12

    invoke-static {}, Ls2/b;->J()Ls2/b;

    move-result-object v13

    invoke-virtual {v13}, Ls2/b;->M()Z

    move-result v13

    if-nez v13, :cond_13e

    invoke-virtual {p0, v5}, Landroidx/fragment/app/Fragment;->I(I)Ljava/lang/String;

    const/high16 v5, -0x10000

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_13e
    invoke-virtual {p0, v12}, Lcom/nvshen/chmp4/m;->x1(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v5

    invoke-virtual {v6, v5}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v1, 0x7f09005a

    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/EditText;

    const v5, 0x7f090050

    invoke-virtual {p1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/Button;

    new-instance v6, Lcom/nvshen/chmp4/m$q;

    invoke-direct {v6, p0, v1, v0}, Lcom/nvshen/chmp4/m$q;-><init>(Lcom/nvshen/chmp4/m;Landroid/widget/EditText;Landroid/widget/TextView;)V

    invoke-virtual {v5, v6}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f090054

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    new-instance v1, Lcom/nvshen/chmp4/m$r;

    invoke-direct {v1, p0, v3}, Lcom/nvshen/chmp4/m$r;-><init>(Lcom/nvshen/chmp4/m;Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f090056

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    new-instance v1, Lcom/nvshen/chmp4/m$s;

    invoke-direct {v1, p0}, Lcom/nvshen/chmp4/m$s;-><init>(Lcom/nvshen/chmp4/m;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f09013b

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Switch;

    sget-object v1, Lcom/nvshen/chmp4/m;->c0:Ln2/e;

    if-eqz v1, :cond_1b0

    invoke-virtual {v1}, Ln2/e;->e()V

    const/4 v1, 0x0

    sput-object v1, Lcom/nvshen/chmp4/m;->c0:Ln2/e;

    invoke-virtual {p0}, Lcom/nvshen/chmp4/m;->s1()V

    invoke-virtual {v0, v4}, Landroid/widget/Switch;->setChecked(Z)V

    :cond_1b0
    new-instance v1, Lcom/nvshen/chmp4/m$t;

    invoke-direct {v1, p0}, Lcom/nvshen/chmp4/m$t;-><init>(Lcom/nvshen/chmp4/m;)V

    invoke-virtual {v0, v1}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    const v0, 0x7f09013c

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Switch;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    const-string/jumbo v5, "checkSu"

    invoke-virtual {v1, v5}, Lcom/nvshen/chmp4/d;->l(Ljava/lang/String;)I

    move-result v1

    const/16 v5, 0xfc

    if-ne v1, v5, :cond_1d6

    invoke-virtual {v0, v4}, Landroid/widget/Switch;->setChecked(Z)V

    goto/32 :goto_1e3

    :cond_1d6
    const/16 v4, 0xfb

    if-ne v1, v4, :cond_1e0

    invoke-virtual {v0, v7}, Landroid/widget/Switch;->setChecked(Z)V

    goto/32 :goto_1e3

    :cond_1e0
    invoke-virtual {v0, v7}, Landroid/widget/Switch;->setEnabled(Z)V

    :goto_1e3
    new-instance v1, Lcom/nvshen/chmp4/m$u;

    invoke-direct {v1, p0}, Lcom/nvshen/chmp4/m$u;-><init>(Lcom/nvshen/chmp4/m;)V

    invoke-virtual {v0, v1}, Landroid/widget/Switch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    const v0, 0x7f090053

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Landroid/widget/Button;

    new-instance v13, Lcom/nvshen/chmp4/m$v;

    move-object v0, v13

    move-object v1, p0

    move-object v4, v8

    move-object v5, v10

    move-object v6, v9

    move-object v7, v11

    invoke-direct/range {v0 .. v7}, Lcom/nvshen/chmp4/m$v;-><init>(Lcom/nvshen/chmp4/m;Landroid/widget/Spinner;Landroid/content/Context;Landroid/widget/Spinner;Landroid/widget/Spinner;Landroid/widget/Spinner;Landroid/widget/Spinner;)V

    invoke-virtual {v12, v13}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f090055

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    new-instance v0, Lcom/nvshen/chmp4/m$a;

    invoke-direct {v0, p0}, Lcom/nvshen/chmp4/m$a;-><init>(Lcom/nvshen/chmp4/m;)V

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public x0()V
    .registers 3

    invoke-super {p0}, Landroidx/fragment/app/Fragment;->x0()V

    iget-object v0, p0, Lcom/nvshen/chmp4/m;->Z:Landroid/os/Handler;

    iget-object v1, p0, Lcom/nvshen/chmp4/m;->a0:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, Lcom/nvshen/chmp4/m;->A1()V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    sget-object v1, Lcom/nvshen/chmp4/m;->b0:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->P(Ljava/lang/String;)V

    return-void
.end method

.method public x1(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .registers 8

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    sget-object v0, Lg1/g;->b:Lg1/g;

    sget-object v1, Lg2/f;->d:Lg2/f;

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lg1/g;->c:Lg1/g;

    const-string/jumbo v1, "utf-8"

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lg1/g;->g:Lg1/g;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v5, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lp2/b;

    invoke-direct {v0}, Lp2/b;-><init>()V

    :try_start_23
    sget-object v2, Lg1/a;->m:Lg1/a;

    const/16 v3, 0x80

    const/16 v4, 0x80

    move-object v1, p1

    invoke-virtual/range {v0 .. v5}, Lp2/b;->c(Ljava/lang/String;Lg1/a;IILjava/util/Map;)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_2e
    .catch Lg1/v; {:try_start_23 .. :try_end_2e} :catch_31

    goto/32 :goto_36

    :catch_31
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    const/4 p1, 0x0

    :goto_36
    return-object p1
.end method
