.class public Lcom/nvshen/chmp4/SplashActivity;
.super Landroidx/appcompat/app/c;


# static fields
.field public static v:I


# instance fields
.field private u:I


# direct methods
.method static constructor <clinit>()V
    .registers 3

    const/16 v0, 0x27

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    const/4 v0, 0x0

    sput-boolean v0, Ls2/b;->c:Z

    invoke-static {}, Ls2/b$a;->a()Ls2/b$a;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Ls2/b$a;->b(I)Ls2/b$a;

    move-result-object v0

    const-wide/16 v1, 0xa

    invoke-virtual {v0, v1, v2}, Ls2/b$a;->c(J)Ls2/b$a;

    move-result-object v0

    invoke-static {v0}, Ls2/b;->N(Ls2/b$a;)V

    const/4 v0, 0x1

    sput v0, Lcom/nvshen/chmp4/SplashActivity;->v:I

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    invoke-direct {p0}, Landroidx/appcompat/app/c;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/nvshen/chmp4/SplashActivity;->u:I

    return-void
.end method

.method public static synthetic H(Lcom/nvshen/chmp4/SplashActivity;Ls2/b;)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/nvshen/chmp4/SplashActivity;->J(Ls2/b;)V

    return-void
.end method

.method private I()V
    .registers 5

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/app/Activity;->getPreferences(I)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string/jumbo v1, "p"

    const-string/jumbo v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5f

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_5f

    const-string/jumbo v0, "PATH"

    invoke-static {v0}, Landroid/system/Os;->getenv(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :try_start_27
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, ":"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-static {v0, v2, v3}, Landroid/system/Os;->setenv(Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v2, "su"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5f

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/b;->i(Ljava/lang/String;)V
    :try_end_58
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_58} :catch_5b

    goto/32 :goto_5f

    :catch_5b
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :cond_5f
    :goto_5f
    invoke-virtual {p0}, Landroidx/appcompat/app/c;->y()Landroidx/appcompat/app/a;

    move-result-object v0

    if-eqz v0, :cond_6c

    invoke-virtual {p0}, Landroidx/appcompat/app/c;->y()Landroidx/appcompat/app/a;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/appcompat/app/a;->l()V

    :cond_6c
    new-instance v0, Lr2/m;

    invoke-direct {v0, p0}, Lr2/m;-><init>(Lcom/nvshen/chmp4/SplashActivity;)V

    invoke-static {v0}, Ls2/b;->K(Ls2/b$b;)V

    return-void
.end method

.method private synthetic J(Ls2/b;)V
    .registers 4

    invoke-virtual {p1}, Ls2/b;->M()Z

    move-result p1

    if-nez p1, :cond_a

    invoke-virtual {p0}, Lcom/nvshen/chmp4/SplashActivity;->M()V

    return-void

    :cond_a
    const-string p1, "getenforce"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$e;->c()Ljava/util/List;

    move-result-object v0

    const-string/jumbo v1, "Enforcing"

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6e

    const-string/jumbo v0, "setenforce 0"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$e;->c()Ljava/util/List;

    move-result-object p1

    const-string/jumbo v0, "Permissive"

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_61

    const-string p1, "HOOK"

    const-string/jumbo v0, "setenforce 0 fail!"

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const p1, 0x7f10002c

    invoke-virtual {p0, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lk2/o;->j(Ljava/lang/CharSequence;)V

    goto/32 :goto_6e

    :cond_61
    const-string p1, "setenforce 1"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object p1

    invoke-virtual {p1}, Ls2/b$d;->i()Ls2/b$e;

    :cond_6e
    :goto_6e
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/nvshen/chmp4/MainActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public static K(Landroid/content/Context;)V
    .registers 3

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    invoke-static {v0}, Landroid/content/Intent;->makeRestartActivityTask(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/lang/Runtime;->exit(I)V

    return-void
.end method

.method private L()V
    .registers 3

    const-string/jumbo v0, "android.permission.READ_EXTERNAL_STORAGE"

    invoke-static {p0, v0}, Ln/a;->i(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1f

    const v1, 0x7f100084

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lk2/o;->h(Ljava/lang/CharSequence;)V

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    sget v1, Lcom/nvshen/chmp4/SplashActivity;->v:I

    invoke-static {p0, v0, v1}, Ln/a;->h(Landroid/app/Activity;[Ljava/lang/String;I)V

    goto/32 :goto_28

    :cond_1f
    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    sget v1, Lcom/nvshen/chmp4/SplashActivity;->v:I

    invoke-static {p0, v0, v1}, Ln/a;->h(Landroid/app/Activity;[Ljava/lang/String;I)V

    :goto_28
    return-void
.end method


# virtual methods
.method M()V
    .registers 6

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/app/Activity;->getPreferences(I)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string/jumbo v2, "p"

    const-string/jumbo v3, ""

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Landroid/widget/EditText;

    invoke-direct {v2, p0}, Landroid/widget/EditText;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1d

    invoke-virtual {v2, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    :cond_1d
    new-instance v1, Landroidx/appcompat/app/b$a;

    invoke-direct {v1, p0}, Landroidx/appcompat/app/b$a;-><init>(Landroid/content/Context;)V

    const v3, 0x7f1000a6

    invoke-virtual {v1, v3}, Landroidx/appcompat/app/b$a;->m(I)Landroidx/appcompat/app/b$a;

    move-result-object v3

    const v4, 0x7f1000a5

    invoke-virtual {v3, v4}, Landroidx/appcompat/app/b$a;->h(I)Landroidx/appcompat/app/b$a;

    move-result-object v3

    const v4, 0x1080027

    invoke-virtual {v3, v4}, Landroidx/appcompat/app/b$a;->f(I)Landroidx/appcompat/app/b$a;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroidx/appcompat/app/b$a;->o(Landroid/view/View;)Landroidx/appcompat/app/b$a;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroidx/appcompat/app/b$a;->d(Z)Landroidx/appcompat/app/b$a;

    move-result-object v0

    new-instance v3, Lcom/nvshen/chmp4/SplashActivity$a;

    invoke-direct {v3, p0}, Lcom/nvshen/chmp4/SplashActivity$a;-><init>(Lcom/nvshen/chmp4/SplashActivity;)V

    const-string/jumbo v4, "\u00d7"

    invoke-virtual {v0, v4, v3}, Landroidx/appcompat/app/b$a;->i(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/b$a;

    const/4 v0, 0x0

    const-string/jumbo v3, "\u2714"

    invoke-virtual {v1, v3, v0}, Landroidx/appcompat/app/b$a;->k(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/b$a;

    invoke-virtual {v1}, Landroidx/appcompat/app/b$a;->a()Landroidx/appcompat/app/b;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroidx/appcompat/app/b;->f(I)Landroid/widget/Button;

    move-result-object v0

    new-instance v1, Lcom/nvshen/chmp4/SplashActivity$b;

    invoke-direct {v1, p0, v2, p0}, Lcom/nvshen/chmp4/SplashActivity$b;-><init>(Lcom/nvshen/chmp4/SplashActivity;Landroid/widget/EditText;Landroid/app/Activity;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "----------begin:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Intent;->getFlags()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "HOOK"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-super {p0, p1}, Landroidx/appcompat/app/c;->onCreate(Landroid/os/Bundle;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object p1

    invoke-virtual {p1}, Lcom/nvshen/chmp4/d;->r()Landroid/content/Context;

    move-result-object p1

    if-eqz p1, :cond_58

    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/nvshen/chmp4/MainActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "----------end:"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getFlags()I

    move-result v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_58
    const-string/jumbo p1, "android.permission.READ_EXTERNAL_STORAGE"

    invoke-static {p0, p1}, Lo/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_65

    invoke-direct {p0}, Lcom/nvshen/chmp4/SplashActivity;->L()V

    return-void

    :cond_65
    invoke-direct {p0}, Lcom/nvshen/chmp4/SplashActivity;->I()V

    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .registers 5

    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/d;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "PERMISSION_GRANTED-----------------"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string/jumbo v0, "DEBUG"

    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    sget p2, Lcom/nvshen/chmp4/SplashActivity;->v:I

    if-ne p1, p2, :cond_3c

    array-length p1, p3

    if-lez p1, :cond_33

    const/4 p1, 0x0

    aget p1, p3, p1

    if-nez p1, :cond_33

    const-string/jumbo p1, "PERMISSION_GRANTED--------1---------"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0}, Lcom/nvshen/chmp4/SplashActivity;->I()V

    goto/32 :goto_3c

    :cond_33
    const-string/jumbo p1, "PERMISSION_DENIED------------2-------------"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :cond_3c
    :goto_3c
    return-void
.end method
