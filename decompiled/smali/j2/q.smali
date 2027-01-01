.class Lj2/q;
.super Lj2/p;
.source "SourceFile"


# direct methods
.method constructor <init>()V
    .registers 1

    invoke-direct {p0}, Lj2/p;-><init>()V

    return-void
.end method

.method private static h(Landroid/content/Context;)Landroid/content/Intent;
    .registers 3

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lj2/a0;->l(Landroid/content/Context;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-static {p0, v0}, Lj2/a0;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_1d

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    :cond_1d
    invoke-static {p0, v0}, Lj2/a0;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_27

    invoke-static {p0}, Lj2/a0;->k(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v0

    :cond_27
    return-object v0
.end method

.method private static i(Landroid/content/Context;)Landroid/content/Intent;
    .registers 3

    invoke-static {}, Lj2/c;->c()Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-static {}, Lj2/b0;->k()Z

    move-result v0

    if-nez v0, :cond_1e

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "android.settings.NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lj2/a0;->l(Landroid/content/Context;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    goto/32 :goto_1f

    :cond_1e
    const/4 v0, 0x0

    :goto_1f
    invoke-static {p0, v0}, Lj2/a0;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_2d

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    :cond_2d
    invoke-static {p0, v0}, Lj2/a0;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_37

    invoke-static {p0}, Lj2/a0;->k(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v0

    :cond_37
    return-object v0
.end method

.method private static j(Landroid/content/Context;)Landroid/content/Intent;
    .registers 3

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "android.settings.action.MANAGE_WRITE_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lj2/a0;->l(Landroid/content/Context;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-static {p0, v0}, Lj2/a0;->a(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_19

    invoke-static {p0}, Lj2/a0;->k(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v0

    :cond_19
    return-object v0
.end method

.method private static k(Landroid/content/Context;)Z
    .registers 2

    const-class v0, Landroid/os/PowerManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/os/PowerManager;->isIgnoringBatteryOptimizations(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method private static l(Landroid/content/Context;)Z
    .registers 2

    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/NotificationManager;

    invoke-virtual {p0}, Landroid/app/NotificationManager;->isNotificationPolicyAccessGranted()Z

    move-result p0

    return p0
.end method

.method private static m(Landroid/content/Context;)Z
    .registers 2

    invoke-static {}, Lj2/c;->l()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-static {p0}, Landroid/provider/Settings$System;->canWrite(Landroid/content/Context;)Z

    move-result p0

    return p0

    :cond_b
    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;
    .registers 4

    const-string/jumbo v0, "android.permission.WRITE_SETTINGS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {p1}, Lj2/q;->j(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_e
    const-string/jumbo v0, "android.permission.ACCESS_NOTIFICATION_POLICY"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-static {p1}, Lj2/q;->i(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_1c
    const-string/jumbo v0, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2a

    invoke-static {p1}, Lj2/q;->h(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p1

    return-object p1

    :cond_2a
    invoke-super {p0, p1, p2}, Lj2/p;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    return-object p1
.end method

.method public b(Landroid/app/Activity;Ljava/lang/String;)Z
    .registers 9

    invoke-static {}, Lj2/c;->f()Z

    move-result v0

    const-string/jumbo v1, "android.permission.POST_NOTIFICATIONS"

    const-string/jumbo v2, "android.permission.READ_EXTERNAL_STORAGE"

    const-string/jumbo v3, "android.permission.ACCESS_FINE_LOCATION"

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v0, :cond_7e

    invoke-static {p2, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-super {p0, p1, p2}, Lj2/p;->b(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1c
    const-string/jumbo v0, "android.permission.NEARBY_WIFI_DEVICES"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_36

    invoke-static {p1, v3}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_34

    invoke-static {p1, v3}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_34

    goto/32 :goto_35

    :cond_34
    move v4, v5

    :goto_35
    return v4

    :cond_36
    const-string/jumbo v0, "android.permission.BODY_SENSORS_BACKGROUND"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_52

    const-string p2, "android.permission.BODY_SENSORS"

    invoke-static {p1, p2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_50

    invoke-static {p1, p2}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_50

    goto/32 :goto_51

    :cond_50
    move v4, v5

    :goto_51
    return v4

    :cond_52
    const-string/jumbo v0, "android.permission.READ_MEDIA_IMAGES"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_6d

    const-string/jumbo v0, "android.permission.READ_MEDIA_VIDEO"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_6d

    const-string/jumbo v0, "android.permission.READ_MEDIA_AUDIO"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7e

    :cond_6d
    invoke-static {p1, v2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_7c

    invoke-static {p1, v2}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_7c

    goto/32 :goto_7d

    :cond_7c
    move v4, v5

    :goto_7d
    return v4

    :cond_7e
    invoke-static {}, Lj2/c;->e()Z

    move-result v0

    if-nez v0, :cond_b1

    const-string/jumbo v0, "android.permission.BLUETOOTH_SCAN"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9e

    invoke-static {p1, v3}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_9c

    invoke-static {p1, v3}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_9c

    goto/32 :goto_9d

    :cond_9c
    move v4, v5

    :goto_9d
    return v4

    :cond_9e
    const-string/jumbo v0, "android.permission.BLUETOOTH_CONNECT"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_b0

    const-string/jumbo v0, "android.permission.BLUETOOTH_ADVERTISE"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b1

    :cond_b0
    return v5

    :cond_b1
    invoke-static {}, Lj2/c;->c()Z

    move-result v0

    if-nez v0, :cond_f5

    const-string/jumbo v0, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d1

    invoke-static {p1, v3}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_cf

    invoke-static {p1, v3}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_cf

    goto/32 :goto_d0

    :cond_cf
    move v4, v5

    :goto_d0
    return v4

    :cond_d1
    const-string/jumbo v0, "android.permission.ACTIVITY_RECOGNITION"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_db

    return v5

    :cond_db
    const-string/jumbo v0, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_f5

    invoke-static {p1, v2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_f3

    invoke-static {p1, v2}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_f3

    goto/32 :goto_f4

    :cond_f3
    move v4, v5

    :goto_f4
    return v4

    :cond_f5
    invoke-static {}, Lj2/c;->o()Z

    move-result v0

    if-nez v0, :cond_105

    const-string/jumbo v0, "android.permission.ACCEPT_HANDOVER"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_105

    return v5

    :cond_105
    invoke-static {}, Lj2/c;->n()Z

    move-result v0

    if-nez v0, :cond_131

    const-string/jumbo v0, "android.permission.ANSWER_PHONE_CALLS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_115

    return v5

    :cond_115
    const-string/jumbo v0, "android.permission.READ_PHONE_NUMBERS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_131

    const-string p2, "android.permission.READ_PHONE_STATE"

    invoke-static {p1, p2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_12f

    invoke-static {p1, p2}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_12f

    goto/32 :goto_130

    :cond_12f
    move v4, v5

    :goto_130
    return v4

    :cond_131
    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_15b

    invoke-static {p2, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_143

    goto/32 :goto_15b

    :cond_143
    invoke-static {p2}, Lj2/a0;->q(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_14a

    return v5

    :cond_14a
    invoke-static {p1, p2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_159

    invoke-static {p1, p2}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_159

    goto/32 :goto_15a

    :cond_159
    move v4, v5

    :goto_15a
    return v4

    :cond_15b
    :goto_15b
    invoke-super {p0, p1, p2}, Lj2/p;->b(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public c(Landroid/content/Context;Ljava/lang/String;)Z
    .registers 8

    invoke-static {}, Lj2/c;->f()Z

    move-result v0

    const-string/jumbo v1, "android.permission.POST_NOTIFICATIONS"

    const-string/jumbo v2, "android.permission.READ_EXTERNAL_STORAGE"

    const-string/jumbo v3, "android.permission.ACCESS_FINE_LOCATION"

    if-nez v0, :cond_58

    invoke-static {p2, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1a

    invoke-super {p0, p1, p2}, Lj2/p;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_1a
    const-string/jumbo v0, "android.permission.NEARBY_WIFI_DEVICES"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_28

    invoke-static {p1, v3}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_28
    const-string/jumbo v0, "android.permission.BODY_SENSORS_BACKGROUND"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_38

    const-string p2, "android.permission.BODY_SENSORS"

    :goto_33
    invoke-static {p1, p2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_38
    const-string/jumbo v0, "android.permission.READ_MEDIA_IMAGES"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_53

    const-string/jumbo v0, "android.permission.READ_MEDIA_VIDEO"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_53

    const-string/jumbo v0, "android.permission.READ_MEDIA_AUDIO"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_58

    :cond_53
    invoke-static {p1, v2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_58
    invoke-static {}, Lj2/c;->e()Z

    move-result v0

    const/4 v4, 0x1

    if-nez v0, :cond_80

    const-string/jumbo v0, "android.permission.BLUETOOTH_SCAN"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6d

    invoke-static {p1, v3}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_6d
    const-string/jumbo v0, "android.permission.BLUETOOTH_CONNECT"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_7f

    const-string/jumbo v0, "android.permission.BLUETOOTH_ADVERTISE"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_80

    :cond_7f
    return v4

    :cond_80
    invoke-static {}, Lj2/c;->d()Z

    move-result v0

    if-nez v0, :cond_a2

    const-string/jumbo v0, "android.permission.MANAGE_EXTERNAL_STORAGE"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_a2

    invoke-static {p1, v2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_a0

    const-string p2, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-static {p1, p2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_a0

    goto/32 :goto_a1

    :cond_a0
    const/4 v4, 0x0

    :goto_a1
    return v4

    :cond_a2
    invoke-static {}, Lj2/c;->c()Z

    move-result v0

    if-nez v0, :cond_ce

    const-string/jumbo v0, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_b6

    invoke-static {p1, v3}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_b6
    const-string/jumbo v0, "android.permission.ACTIVITY_RECOGNITION"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_c0

    return v4

    :cond_c0
    const-string/jumbo v0, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_ce

    invoke-static {p1, v2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_ce
    invoke-static {}, Lj2/c;->o()Z

    move-result v0

    if-nez v0, :cond_de

    const-string/jumbo v0, "android.permission.ACCEPT_HANDOVER"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_de

    return v4

    :cond_de
    invoke-static {}, Lj2/c;->n()Z

    move-result v0

    if-nez v0, :cond_fc

    const-string/jumbo v0, "android.permission.ANSWER_PHONE_CALLS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_ee

    return v4

    :cond_ee
    const-string/jumbo v0, "android.permission.READ_PHONE_NUMBERS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_fc

    const-string p2, "android.permission.READ_PHONE_STATE"

    goto/32 :goto_33

    :cond_fc
    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_148

    invoke-static {p2, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_10e

    goto/32 :goto_148

    :cond_10e
    invoke-static {p2}, Lj2/a0;->q(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_143

    const-string/jumbo v0, "android.permission.WRITE_SETTINGS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_122

    invoke-static {p1}, Lj2/q;->m(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_122
    const-string/jumbo v0, "android.permission.ACCESS_NOTIFICATION_POLICY"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_130

    invoke-static {p1}, Lj2/q;->l(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_130
    const-string/jumbo v0, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"

    invoke-static {p2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_13e

    invoke-static {p1}, Lj2/q;->k(Landroid/content/Context;)Z

    move-result p1

    return p1

    :cond_13e
    invoke-super {p0, p1, p2}, Lj2/p;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_143
    invoke-static {p1, p2}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_148
    :goto_148
    invoke-super {p0, p1, p2}, Lj2/p;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
