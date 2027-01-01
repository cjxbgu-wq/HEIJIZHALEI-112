.class Lj2/p;
.super Lj2/o;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .registers 1

    invoke-direct {p0}, Lj2/o;-><init>()V

    return-void
.end method

.method private static f(Landroid/content/Context;)Landroid/content/Intent;
    .registers 3

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "android.settings.USAGE_ACCESS_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {}, Lj2/c;->c()Z

    move-result v1

    if-eqz v1, :cond_15

    invoke-static {p0}, Lj2/a0;->l(Landroid/content/Context;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    :cond_15
    invoke-static {p0, v0}, Lj2/a0;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_1f

    invoke-static {p0}, Lj2/a0;->k(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v0

    :cond_1f
    return-object v0
.end method

.method private static g(Landroid/content/Context;)Z
    .registers 2

    const-string/jumbo v0, "android:get_usage_stats"

    invoke-static {p0, v0}, Lj2/a0;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .registers 4

    const-string/jumbo v0, "android.permission.PACKAGE_USAGE_STATS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {p1}, Lj2/p;->f(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_e
    invoke-super {p0, p1, p2}, Lj2/o;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    return-object p1
.end method

.method public b(Landroid/app/Activity;Ljava/lang/String;)Z
    .registers 4

    const-string/jumbo v0, "android.permission.PACKAGE_USAGE_STATS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b

    const/4 p1, 0x0

    return p1

    :cond_b
    invoke-super {p0, p1, p2}, Lj2/o;->b(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public c(Landroid/content/Context;Ljava/lang/String;)Z
    .registers 4

    const-string/jumbo v0, "android.permission.PACKAGE_USAGE_STATS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {p1}, Lj2/p;->g(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_e
    invoke-super {p0, p1, p2}, Lj2/o;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
