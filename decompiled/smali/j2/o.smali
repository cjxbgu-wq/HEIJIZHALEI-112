.class Lj2/o;
.super Lj2/n;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .registers 1

    invoke-direct {p0}, Lj2/n;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .registers 4

    const-string/jumbo v0, "android.permission.SYSTEM_ALERT_WINDOW"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {p1}, Lj2/d0;->a(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_e
    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-static {p1}, Lj2/d;->a(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_1c
    const-string/jumbo v0, "android.permission.NOTIFICATION_SERVICE"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2a

    invoke-static {p1}, Lj2/g;->a(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_2a
    invoke-static {}, Lj2/c;->f()Z

    move-result v0

    if-nez v0, :cond_3e

    const-string/jumbo v0, "android.permission.POST_NOTIFICATIONS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3e

    invoke-static {p1}, Lj2/g;->a(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_3e
    invoke-super {p0, p1, p2}, Lj2/n;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    return-object p1
.end method

.method public b(Landroid/app/Activity;Ljava/lang/String;)Z
    .registers 5

    const-string/jumbo v0, "android.permission.SYSTEM_ALERT_WINDOW"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    return v1

    :cond_b
    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-static {p1}, Lj2/d;->d(Landroid/app/Activity;)Z

    move-result p1

    return p1

    :cond_19
    const-string/jumbo v0, "android.permission.NOTIFICATION_SERVICE"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_23

    return v1

    :cond_23
    invoke-static {}, Lj2/c;->f()Z

    move-result v0

    if-nez v0, :cond_33

    const-string/jumbo v0, "android.permission.POST_NOTIFICATIONS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_33

    return v1

    :cond_33
    invoke-super {p0, p1, p2}, Lj2/n;->b(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public c(Landroid/content/Context;Ljava/lang/String;)Z
    .registers 4

    const-string/jumbo v0, "android.permission.SYSTEM_ALERT_WINDOW"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {p1}, Lj2/d0;->b(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_e
    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-static {p1}, Lj2/d;->b(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_1c
    const-string/jumbo v0, "android.permission.NOTIFICATION_SERVICE"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2a

    invoke-static {p1}, Lj2/g;->b(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_2a
    invoke-static {}, Lj2/c;->f()Z

    move-result v0

    if-nez v0, :cond_3e

    const-string/jumbo v0, "android.permission.POST_NOTIFICATIONS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3e

    invoke-static {p1}, Lj2/g;->b(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_3e
    invoke-super {p0, p1, p2}, Lj2/n;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
