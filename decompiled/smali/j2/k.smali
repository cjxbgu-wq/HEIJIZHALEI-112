.class final Lj2/k;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static a(Landroid/app/Activity;Z)Z
    .registers 4

    const/4 v0, 0x0

    if-nez p0, :cond_e

    if-nez p1, :cond_6

    return v0

    :cond_6
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "The instance of the context must be an activity object"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_e
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-eqz v1, :cond_1f

    if-nez p1, :cond_17

    return v0

    :cond_17
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "The activity has been finishing, please manually determine the status of the activity"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1f
    invoke-static {}, Lj2/c;->g()Z

    move-result v1

    if-eqz v1, :cond_36

    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    move-result p0

    if-eqz p0, :cond_36

    if-nez p1, :cond_2e

    return v0

    :cond_2e
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "The activity has been destroyed, please manually determine the status of the activity"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_36
    const/4 p0, 0x1

    return p0
.end method

.method static b(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.BODY_SENSORS_BACKGROUND"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    return-void

    :cond_a
    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_25

    const-string/jumbo v0, "android.permission.BODY_SENSORS"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    goto/32 :goto_25

    :cond_1c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "Applying for background sensor permissions must contain android.permission.BODY_SENSORS"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_25
    :goto_25
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_29
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5c

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string/jumbo v1, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {v0, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_53

    const-string/jumbo v1, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-static {v0, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4a

    goto/32 :goto_29

    :cond_4a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_MEDIA_LOCATION at the same time is not supported"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_53
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_BACKGROUND_LOCATION at the same time is not supported"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5c
    return-void
.end method

.method static c(Ljava/util/List;)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    return-void

    :cond_a
    const-string/jumbo v1, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {p0, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v2

    const-string/jumbo v3, "android.permission.ACCESS_FINE_LOCATION"

    if-eqz v2, :cond_28

    invoke-static {p0, v3}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1f

    goto/32 :goto_28

    :cond_1f
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "Applying for background positioning permissions must include android.permission.ACCESS_FINE_LOCATION"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_28
    :goto_28
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2c
    :goto_2c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_56

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2, v3}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_2c

    invoke-static {v2, v1}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_2c

    invoke-static {v2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4d

    goto/32 :goto_2c

    :cond_4d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "Because it includes background location permissions, do not apply for permissions unrelated to location"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_56
    return-void
.end method

.method static d(Ljava/util/List;Ljava/lang/String;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lj2/a$c;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const v0, 0x7fffffff

    invoke-static {p0, p1, v0}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    return-void
.end method

.method static e(Ljava/util/List;Ljava/lang/String;I)V
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lj2/a$c;",
            ">;",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1b

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj2/a$c;

    iget-object v1, v0, Lj2/a$c;->a:Ljava/lang/String;

    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto/32 :goto_1c

    :cond_1b
    const/4 v0, 0x0

    :goto_1c
    if-eqz v0, :cond_7a

    iget p0, v0, Lj2/a$c;->b:I

    if-ge p0, p2, :cond_79

    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "The AndroidManifest.xml file <uses-permission android:name=\""

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\" android:maxSdkVersion=\""

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "\" /> does not meet the requirements, "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const p1, 0x7fffffff

    if-eq p2, p1, :cond_58

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p1, "the minimum requirement for maxSdkVersion is "

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    goto/32 :goto_6e

    :cond_58
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "please delete the android:maxSdkVersion=\""

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, "\" attribute"

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_6e
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_79
    return-void

    :cond_7a
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\""

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\" />"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static f(Landroid/content/Context;Ljava/util/List;Lj2/a;)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lj2/a;",
            ")V"
        }
    .end annotation

    if-nez p2, :cond_3

    return-void

    :cond_3
    iget-object v0, p2, Lj2/a;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_148

    invoke-static {}, Lj2/c;->m()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p2

    iget p2, p2, Landroid/content/pm/ApplicationInfo;->minSdkVersion:I

    goto/32 :goto_25

    :cond_1a
    iget-object p2, p2, Lj2/a;->b:Lj2/a$e;

    if-eqz p2, :cond_23

    iget p2, p2, Lj2/a$e;->a:I

    goto/32 :goto_25

    :cond_23
    const/16 p2, 0x17

    :goto_25
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_29
    :goto_29
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_147

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    const-string/jumbo v2, "android.permission.NOTIFICATION_SERVICE"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_29

    const-string/jumbo v2, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_29

    const-string/jumbo v2, "android.permission.BIND_VPN_SERVICE"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_29

    const-string/jumbo v2, "android.permission.PICTURE_IN_PICTURE"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5c

    goto/32 :goto_29

    :cond_5c
    invoke-static {v0, v1}, Lj2/k;->d(Ljava/util/List;Ljava/lang/String;)V

    const-string/jumbo v2, "android.permission.BODY_SENSORS_BACKGROUND"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_71

    const-string/jumbo v1, "android.permission.BODY_SENSORS"

    :goto_6b
    invoke-static {v0, v1}, Lj2/k;->d(Ljava/util/List;Ljava/lang/String;)V

    goto/32 :goto_29

    :cond_71
    const-string/jumbo v2, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    const/16 v3, 0x1f

    const-string/jumbo v4, "android.permission.ACCESS_FINE_LOCATION"

    const/16 v5, 0x1e

    if-eqz v2, :cond_96

    invoke-static {p0}, Lj2/c;->b(Landroid/content/Context;)I

    move-result v1

    if-lt v1, v3, :cond_90

    invoke-static {v0, v4, v5}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    const-string/jumbo v1, "android.permission.ACCESS_COARSE_LOCATION"

    goto/32 :goto_6b

    :cond_90
    invoke-static {v0, v4}, Lj2/k;->d(Ljava/util/List;Ljava/lang/String;)V

    goto/32 :goto_29

    :cond_96
    const/16 v2, 0x21

    const-string/jumbo v6, "android.permission.READ_EXTERNAL_STORAGE"

    if-ge p2, v2, :cond_d2

    const-string/jumbo v2, "android.permission.READ_MEDIA_IMAGES"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    const/16 v7, 0x20

    if-nez v2, :cond_cc

    const-string/jumbo v2, "android.permission.READ_MEDIA_VIDEO"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_cc

    const-string/jumbo v2, "android.permission.READ_MEDIA_AUDIO"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_bd

    goto/32 :goto_cc

    :cond_bd
    const-string/jumbo v2, "android.permission.NEARBY_WIFI_DEVICES"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_d2

    invoke-static {v0, v4, v7}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    goto/32 :goto_29

    :cond_cc
    :goto_cc
    invoke-static {v0, v6, v7}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    goto/32 :goto_29

    :cond_d2
    if-ge p2, v3, :cond_10a

    const-string/jumbo v2, "android.permission.BLUETOOTH_SCAN"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    const-string/jumbo v3, "android.permission.BLUETOOTH_ADMIN"

    if-eqz v2, :cond_e9

    invoke-static {v0, v3, v5}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    invoke-static {v0, v4, v5}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    goto/32 :goto_29

    :cond_e9
    const-string/jumbo v2, "android.permission.BLUETOOTH_CONNECT"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_fb

    const-string/jumbo v1, "android.permission.BLUETOOTH"

    invoke-static {v0, v1, v5}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    goto/32 :goto_29

    :cond_fb
    const-string/jumbo v2, "android.permission.BLUETOOTH_ADVERTISE"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_10a

    invoke-static {v0, v3, v5}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    goto/32 :goto_29

    :cond_10a
    if-ge p2, v5, :cond_123

    const-string/jumbo v2, "android.permission.MANAGE_EXTERNAL_STORAGE"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_123

    const/16 v1, 0x1d

    invoke-static {v0, v6, v1}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    const-string/jumbo v2, "android.permission.WRITE_EXTERNAL_STORAGE"

    :goto_11d
    invoke-static {v0, v2, v1}, Lj2/k;->e(Ljava/util/List;Ljava/lang/String;I)V

    goto/32 :goto_29

    :cond_123
    const/16 v2, 0x1a

    if-ge p2, v2, :cond_138

    const-string/jumbo v2, "android.permission.READ_PHONE_NUMBERS"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_138

    const/16 v1, 0x19

    const-string/jumbo v2, "android.permission.READ_PHONE_STATE"

    goto/32 :goto_11d

    :cond_138
    const-string/jumbo v2, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {v1, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_29

    const-string/jumbo v1, "android.permission.QUERY_ALL_PACKAGES"

    goto/32 :goto_6b

    :cond_147
    return-void

    :cond_148
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No permissions are registered in the AndroidManifest.xml file"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static g(Landroid/content/Context;Ljava/util/List;)V
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_a

    return-void

    :cond_a
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_e
    :goto_e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const-string/jumbo v3, "android.permission.READ_MEDIA_IMAGES"

    const-string/jumbo v4, "android.permission.READ_EXTERNAL_STORAGE"

    const-string/jumbo v5, "android.permission.MANAGE_EXTERNAL_STORAGE"

    if-eqz v2, :cond_4f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_e

    invoke-static {v2, v3}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_e

    invoke-static {v2, v4}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_e

    const-string/jumbo v3, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-static {v2, v3}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_e

    invoke-static {v2, v5}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_47

    goto/32 :goto_e

    :cond_47
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Because it includes access media location permissions, do not apply for permissions unrelated to access media location"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_4f
    invoke-static {p0}, Lj2/c;->b(Landroid/content/Context;)I

    move-result p0

    const/16 v0, 0x21

    if-lt p0, v0, :cond_6e

    invoke-static {p1, v3}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_85

    invoke-static {p1, v5}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_66

    goto/32 :goto_85

    :cond_66
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "You must add android.permission.READ_MEDIA_IMAGES or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6e
    invoke-static {p1, v4}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_85

    invoke-static {p1, v5}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_7d

    goto/32 :goto_85

    :cond_7d
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "You must add android.permission.READ_EXTERNAL_STORAGE or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_85
    :goto_85
    return-void
.end method

.method static h(Ljava/util/List;Lj2/a;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lj2/a;",
            ")V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.BLUETOOTH_SCAN"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    const-string/jumbo v2, "android.permission.NEARBY_WIFI_DEVICES"

    if-nez v1, :cond_13

    invoke-static {p0, v2}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_13

    return-void

    :cond_13
    const-string/jumbo v1, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {p0, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_1d

    return-void

    :cond_1d
    if-nez p1, :cond_20

    return-void

    :cond_20
    iget-object p0, p1, Lj2/a;->c:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_26
    :goto_26
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_c7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lj2/a$c;

    iget-object v3, p1, Lj2/a$c;->a:Ljava/lang/String;

    invoke-static {v3, v0}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_45

    iget-object v3, p1, Lj2/a$c;->a:Ljava/lang/String;

    invoke-static {v3, v2}, Lj2/a0;->g(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_45

    goto/32 :goto_26

    :cond_45
    invoke-virtual {p1}, Lj2/a$c;->a()Z

    move-result v3

    if-nez v3, :cond_26

    iget p0, p1, Lj2/a$c;->b:I

    const v0, 0x7fffffff

    const-string/jumbo v2, "\" "

    if-eq p0, v0, :cond_6f

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "android:maxSdkVersion=\""

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p1, Lj2/a$c;->b:I

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    goto/32 :goto_71

    :cond_6f
    const-string p0, ""

    :goto_71
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v4, "If your app doesn\'t use "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p1, Lj2/a$c;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v4, " to get physical location, please change the <uses-permission android:name=\""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p1, Lj2/a$c;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, "/> node in the manifest file to <uses-permission android:name=\""

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lj2/a$c;->a:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, "\" android:usesPermissionFlags=\"neverForLocation\" "

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "/> node, if your app need use "

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p1, Lj2/a$c;->a:Ljava/lang/String;

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " to get physical location, also need to add "

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " permissions"

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_c7
    return-void
.end method

.method static i(Ljava/util/List;Lj2/a;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lj2/a;",
            ")V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_a

    return-void

    :cond_a
    if-nez p1, :cond_d

    return-void

    :cond_d
    iget-object p0, p1, Lj2/a;->f:Ljava/util/List;

    const/4 p1, 0x0

    :goto_10
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v1

    if-ge p1, v1, :cond_2a

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj2/a$d;

    iget-object v1, v1, Lj2/a$d;->b:Ljava/lang/String;

    invoke-static {v1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_25

    return-void

    :cond_25
    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_10

    :cond_2a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "No service registered permission attribute, please register <service android:permission=\"android.permission.BIND_NOTIFICATION_LISTENER_SERVICE\" > in AndroidManifest.xml"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static j(Ljava/util/List;Z)Z
    .registers 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)Z"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p0, :cond_89

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_c

    goto/32 :goto_89

    :cond_c
    invoke-static {}, Lj2/c;->a()I

    move-result v1

    const/16 v2, 0x21

    const/4 v3, 0x1

    if-le v1, v2, :cond_16

    return v3

    :cond_16
    if-eqz p1, :cond_88

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    const-class v1, Lj2/i;

    invoke-virtual {v1}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v1

    array-length v2, v1

    if-nez v2, :cond_27

    return v3

    :cond_27
    array-length v2, v1

    :goto_28
    if-ge v0, v2, :cond_51

    aget-object v4, v1, v0

    const-class v5, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3b

    goto/32 :goto_4c

    :cond_3b
    const/4 v5, 0x0

    :try_start_3c
    invoke-virtual {v4, v5}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {p1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_45
    .catch Ljava/lang/IllegalAccessException; {:try_start_3c .. :try_end_45} :catch_48

    goto/32 :goto_4c

    :catch_48
    move-exception v4

    invoke-virtual {v4}, Ljava/lang/IllegalAccessException;->printStackTrace()V

    :goto_4c
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_28

    :cond_51
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_55
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_88

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_6a

    goto/32 :goto_55

    :cond_6a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "The "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, " is not a dangerous permission or special permission, please do not request dynamically"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_88
    return v3

    :cond_89
    :goto_89
    if-nez p1, :cond_8c

    return v0

    :cond_8c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "The requested permission cannot be empty"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static k(Landroid/app/Activity;Ljava/util/List;Lj2/a;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lj2/a;",
            ")V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.PICTURE_IN_PICTURE"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_a

    return-void

    :cond_a
    if-nez p2, :cond_d

    return-void

    :cond_d
    iget-object p1, p2, Lj2/a;->e:Ljava/util/List;

    const/4 p2, 0x0

    :goto_10
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-ge p2, v0, :cond_26

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj2/a$a;

    iget-boolean v0, v0, Lj2/a$a;->b:Z

    if-eqz v0, :cond_21

    return-void

    :cond_21
    add-int/lit8 p2, p2, 0x1

    goto/32 :goto_10

    :cond_26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const-string p2, ""

    invoke-virtual {p1, p0, p2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "No activity registered supportsPictureInPicture attribute, please register \n<activity android:name=\""

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\" android:supportsPictureInPicture=\"true\" > in AndroidManifest.xml"

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static l(Landroid/content/Context;Ljava/util/List;Lj2/a;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lj2/a;",
            ")V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.READ_MEDIA_IMAGES"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    const-string/jumbo v2, "android.permission.READ_EXTERNAL_STORAGE"

    const-string/jumbo v3, "android.permission.MANAGE_EXTERNAL_STORAGE"

    if-nez v1, :cond_37

    const-string/jumbo v1, "android.permission.READ_MEDIA_VIDEO"

    invoke-static {p1, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_37

    const-string/jumbo v1, "android.permission.READ_MEDIA_AUDIO"

    invoke-static {p1, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_37

    invoke-static {p1, v3}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_37

    invoke-static {p1, v2}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_37

    const-string/jumbo v1, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-static {p1, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_37

    return-void

    :cond_37
    invoke-static {p0}, Lj2/c;->b(Landroid/content/Context;)I

    move-result v1

    const/16 v4, 0x21

    if-lt v1, v4, :cond_50

    invoke-static {p1, v2}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_48

    goto/32 :goto_50

    :cond_48
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "When targetSdkVersion >= 33 should use android.permission.READ_MEDIA_IMAGES, android.permission.READ_MEDIA_VIDEO, android.permission.READ_MEDIA_AUDIO instead of android.permission.READ_EXTERNAL_STORAGE"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_50
    :goto_50
    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_57

    return-void

    :cond_57
    const-string/jumbo v0, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_61

    return-void

    :cond_61
    if-nez p2, :cond_64

    return-void

    :cond_64
    iget-object p2, p2, Lj2/a;->d:Lj2/a$b;

    if-nez p2, :cond_69

    return-void

    :cond_69
    invoke-static {p0}, Lj2/a0;->p(Landroid/content/Context;)Z

    move-result v0

    invoke-static {p0}, Lj2/c;->b(Landroid/content/Context;)I

    move-result p0

    iget-boolean p2, p2, Lj2/a$b;->b:Z

    const/16 v1, 0x1d

    if-lt p0, v1, :cond_8c

    if-nez p2, :cond_8c

    invoke-static {p1, v3}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p2

    if-nez p2, :cond_84

    if-eqz v0, :cond_84

    goto/32 :goto_8c

    :cond_84
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Please register the android:requestLegacyExternalStorage=\"true\" attribute in the AndroidManifest.xml file, otherwise it will cause incompatibility with the old version"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8c
    :goto_8c
    const/16 p2, 0x1e

    if-lt p0, p2, :cond_a3

    invoke-static {p1, v3}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_a3

    if-eqz v0, :cond_9b

    goto/32 :goto_a3

    :cond_9b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "The storage permission application is abnormal. If you have adapted the scope storage, please register the <meta-data android:name=\"ScopedStorage\" android:value=\"true\" /> attribute in the AndroidManifest.xml file. If there is no adaptation scope storage, please use android.permission.MANAGE_EXTERNAL_STORAGE to apply for permission"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_a3
    :goto_a3
    return-void
.end method

.method static m(Landroid/content/Context;Ljava/util/List;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string/jumbo v0, "android.permission.POST_NOTIFICATIONS"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d5

    const-string/jumbo v0, "android.permission.NEARBY_WIFI_DEVICES"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d5

    const-string/jumbo v0, "android.permission.BODY_SENSORS_BACKGROUND"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d5

    const-string/jumbo v0, "android.permission.READ_MEDIA_IMAGES"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d5

    const-string/jumbo v0, "android.permission.READ_MEDIA_VIDEO"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d5

    const-string/jumbo v0, "android.permission.READ_MEDIA_AUDIO"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_39

    goto/32 :goto_d5

    :cond_39
    const-string/jumbo v0, "android.permission.BLUETOOTH_SCAN"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d0

    const-string/jumbo v0, "android.permission.BLUETOOTH_CONNECT"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d0

    const-string/jumbo v0, "android.permission.BLUETOOTH_ADVERTISE"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d0

    const-string/jumbo v0, "android.permission.SCHEDULE_EXACT_ALARM"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_60

    goto/32 :goto_d0

    :cond_60
    const-string/jumbo v0, "android.permission.MANAGE_EXTERNAL_STORAGE"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6e

    const/16 p1, 0x1e

    goto/32 :goto_d7

    :cond_6e
    const-string/jumbo v0, "android.permission.ACCESS_BACKGROUND_LOCATION"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_cb

    const-string/jumbo v0, "android.permission.ACTIVITY_RECOGNITION"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_cb

    const-string/jumbo v0, "android.permission.ACCESS_MEDIA_LOCATION"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_8c

    goto/32 :goto_cb

    :cond_8c
    const-string/jumbo v0, "android.permission.ACCEPT_HANDOVER"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9a

    const/16 p1, 0x1c

    goto/32 :goto_d7

    :cond_9a
    const-string/jumbo v0, "android.permission.REQUEST_INSTALL_PACKAGES"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_c6

    const-string/jumbo v0, "android.permission.ANSWER_PHONE_CALLS"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_c6

    const-string/jumbo v0, "android.permission.READ_PHONE_NUMBERS"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_c6

    const-string/jumbo v0, "android.permission.PICTURE_IN_PICTURE"

    invoke-static {p1, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_c1

    goto/32 :goto_c6

    :cond_c1
    const/16 p1, 0x17

    goto/32 :goto_d7

    :cond_c6
    :goto_c6
    const/16 p1, 0x1a

    goto/32 :goto_d7

    :cond_cb
    :goto_cb
    const/16 p1, 0x1d

    goto/32 :goto_d7

    :cond_d0
    :goto_d0
    const/16 p1, 0x1f

    goto/32 :goto_d7

    :cond_d5
    :goto_d5
    const/16 p1, 0x21

    :goto_d7
    invoke-static {p0}, Lj2/c;->b(Landroid/content/Context;)I

    move-result p0

    if-lt p0, p1, :cond_de

    return-void

    :cond_de
    new-instance p0, Ljava/lang/RuntimeException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "The targetSdkVersion SDK must be "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permissions"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method static n(Ljava/util/List;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    invoke-static {}, Lj2/c;->f()Z

    move-result v0

    const-string/jumbo v1, "android.permission.ACCESS_FINE_LOCATION"

    const-string/jumbo v2, "android.permission.READ_EXTERNAL_STORAGE"

    if-nez v0, :cond_57

    const-string/jumbo v0, "android.permission.POST_NOTIFICATIONS"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_21

    const-string/jumbo v0, "android.permission.NOTIFICATION_SERVICE"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_21

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_21
    const-string/jumbo v0, "android.permission.NEARBY_WIFI_DEVICES"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_33

    invoke-static {p0, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_33

    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_33
    const-string/jumbo v0, "android.permission.READ_MEDIA_IMAGES"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4e

    const-string/jumbo v0, "android.permission.READ_MEDIA_VIDEO"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4e

    const-string/jumbo v0, "android.permission.READ_MEDIA_AUDIO"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_57

    :cond_4e
    invoke-static {p0, v2}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_57

    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_57
    invoke-static {}, Lj2/c;->e()Z

    move-result v0

    if-nez v0, :cond_6f

    const-string/jumbo v0, "android.permission.BLUETOOTH_SCAN"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6f

    invoke-static {p0, v1}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_6f

    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6f
    const-string/jumbo v0, "android.permission.MANAGE_EXTERNAL_STORAGE"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_9f

    invoke-static {p0, v2}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_96

    const-string/jumbo v0, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_96

    invoke-static {}, Lj2/c;->d()Z

    move-result v1

    if-nez v1, :cond_9f

    invoke-interface {p0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto/32 :goto_9f

    :cond_96
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "If you have applied for MANAGE_EXTERNAL_STORAGE permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_9f
    :goto_9f
    invoke-static {}, Lj2/c;->c()Z

    move-result v0

    if-nez v0, :cond_ba

    const-string/jumbo v0, "android.permission.ACTIVITY_RECOGNITION"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_ba

    const-string/jumbo v0, "android.permission.BODY_SENSORS"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_ba

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_ba
    invoke-static {}, Lj2/c;->n()Z

    move-result v0

    if-nez v0, :cond_d5

    const-string/jumbo v0, "android.permission.READ_PHONE_NUMBERS"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d5

    const-string/jumbo v0, "android.permission.READ_PHONE_STATE"

    invoke-static {p0, v0}, Lj2/a0;->f(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_d5

    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_d5
    return-void
.end method
