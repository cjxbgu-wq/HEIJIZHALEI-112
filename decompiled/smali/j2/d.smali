.class final Lj2/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static a(Landroid/content/Context;)Landroid/content/Intent;
    .registers 3

    invoke-static {}, Lj2/b0;->l()Z

    move-result v0

    if-eqz v0, :cond_1a

    const/4 v0, 0x0

    invoke-static {}, Lj2/b0;->m()Z

    move-result v1

    if-eqz v1, :cond_11

    invoke-static {p0}, Lj2/z;->d(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object v0

    :cond_11
    invoke-static {p0}, Lj2/a0;->k(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p0

    invoke-static {v0, p0}, Lj2/c0;->a(Landroid/content/Intent;Landroid/content/Intent;)Landroid/content/Intent;

    move-result-object p0

    return-object p0

    :cond_1a
    invoke-static {p0}, Lj2/a0;->k(Landroid/content/Context;)Landroid/content/Intent;

    move-result-object p0

    return-object p0
.end method

.method static b(Landroid/content/Context;)Z
    .registers 3

    invoke-static {}, Lj2/c;->i()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_8

    return v1

    :cond_8
    invoke-static {}, Lj2/c;->l()Z

    move-result v0

    if-eqz v0, :cond_1c

    invoke-static {p0}, Lj2/d;->e(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1c

    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p0, v0}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p0

    return p0

    :cond_1c
    invoke-static {}, Lj2/b0;->l()Z

    move-result v0

    if-eqz v0, :cond_39

    invoke-static {}, Lj2/d;->c()Z

    move-result v0

    if-eqz v0, :cond_39

    invoke-static {}, Lj2/b0;->m()Z

    move-result v0

    if-nez v0, :cond_2f

    return v1

    :cond_2f
    const/16 v0, 0x2726

    const-string/jumbo v1, "OP_GET_INSTALLED_APPS"

    invoke-static {p0, v1, v0}, Lj2/a0;->d(Landroid/content/Context;Ljava/lang/String;I)Z

    move-result p0

    return p0

    :cond_39
    return v1
.end method

.method private static c()Z
    .registers 3

    invoke-static {}, Lj2/c;->i()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_8

    return v1

    :cond_8
    :try_start_8
    const-class v0, Landroid/app/AppOpsManager;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string/jumbo v2, "OP_GET_INSTALLED_APPS"

    invoke-virtual {v0, v2}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;
    :try_end_18
    .catch Ljava/lang/ClassNotFoundException; {:try_start_8 .. :try_end_18} :catch_20
    .catch Ljava/lang/NoSuchFieldException; {:try_start_8 .. :try_end_18} :catch_19

    return v1

    :catch_19
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/NoSuchFieldException;->printStackTrace()V

    goto/32 :goto_24

    :catch_20
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/ClassNotFoundException;->printStackTrace()V

    :goto_24
    return v1
.end method

.method static d(Landroid/app/Activity;)Z
    .registers 5

    invoke-static {}, Lj2/c;->i()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_8

    return v1

    :cond_8
    invoke-static {}, Lj2/c;->l()Z

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_26

    invoke-static {p0}, Lj2/d;->e(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_26

    const-string/jumbo v0, "com.android.permission.GET_INSTALLED_APPS"

    invoke-static {p0, v0}, Lj2/a0;->e(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_25

    invoke-static {p0, v0}, Lj2/a0;->v(Landroid/app/Activity;Ljava/lang/String;)Z

    move-result p0

    if-nez p0, :cond_25

    move v1, v2

    :cond_25
    return v1

    :cond_26
    invoke-static {}, Lj2/b0;->l()Z

    move-result v0

    if-eqz v0, :cond_3f

    invoke-static {}, Lj2/d;->c()Z

    move-result v0

    if-eqz v0, :cond_3f

    invoke-static {}, Lj2/b0;->m()Z

    move-result v0

    if-nez v0, :cond_39

    return v1

    :cond_39
    invoke-static {p0}, Lj2/d;->b(Landroid/content/Context;)Z

    move-result p0

    xor-int/2addr p0, v2

    return p0

    :cond_3f
    return v1
.end method

.method private static e(Landroid/content/Context;)Z
    .registers 5

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_2
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    const-string/jumbo v3, "com.android.permission.GET_INSTALLED_APPS"

    invoke-virtual {v2, v3, v0}, Landroid/content/pm/PackageManager;->getPermissionInfo(Ljava/lang/String;I)Landroid/content/pm/PermissionInfo;

    move-result-object v2

    if-eqz v2, :cond_29

    invoke-static {}, Lj2/c;->o()Z

    move-result v3

    if-eqz v3, :cond_1d

    invoke-virtual {v2}, Landroid/content/pm/PermissionInfo;->getProtection()I

    move-result p0

    if-ne p0, v1, :cond_1c

    move v0, v1

    :cond_1c
    return v0

    :cond_1d
    iget p0, v2, Landroid/content/pm/PermissionInfo;->protectionLevel:I
    :try_end_1f
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_2 .. :try_end_1f} :catch_25

    and-int/lit8 p0, p0, 0xf

    if-ne p0, v1, :cond_24

    move v0, v1

    :cond_24
    return v0

    :catch_25
    move-exception v2

    invoke-virtual {v2}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    :cond_29
    :try_start_29
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const-string/jumbo v2, "oem_installed_apps_runtime_permission_enable"

    invoke-static {p0, v2}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;)I

    move-result p0
    :try_end_34
    .catch Landroid/provider/Settings$SettingNotFoundException; {:try_start_29 .. :try_end_34} :catch_38

    if-ne p0, v1, :cond_37

    move v0, v1

    :cond_37
    return v0

    :catch_38
    move-exception p0

    invoke-virtual {p0}, Landroid/provider/Settings$SettingNotFoundException;->printStackTrace()V

    return v0
.end method
