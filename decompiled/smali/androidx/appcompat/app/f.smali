.class Landroidx/appcompat/app/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Ljava/lang/reflect/Field;

.field private static b:Z

.field private static c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static d:Z

.field private static e:Ljava/lang/reflect/Field;

.field private static f:Z

.field private static g:Ljava/lang/reflect/Field;

.field private static h:Z


# direct methods
.method static a(Landroid/content/res/Resources;)V
    .registers 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_7

    return-void

    :cond_7
    invoke-static {p0}, Landroidx/appcompat/app/f;->b(Landroid/content/res/Resources;)V

    return-void
.end method

.method private static b(Landroid/content/res/Resources;)V
    .registers 6

    sget-boolean v0, Landroidx/appcompat/app/f;->h:Z

    const/4 v1, 0x1

    const-string/jumbo v2, "ResourcesFlusher"

    if-nez v0, :cond_22

    :try_start_8
    const-class v0, Landroid/content/res/Resources;

    const-string/jumbo v3, "mResourcesImpl"

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Landroidx/appcompat/app/f;->g:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_16
    .catch Ljava/lang/NoSuchFieldException; {:try_start_8 .. :try_end_16} :catch_19

    goto/32 :goto_20

    :catch_19
    move-exception v0

    const-string/jumbo v3, "Could not retrieve Resources#mResourcesImpl field"

    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_20
    sput-boolean v1, Landroidx/appcompat/app/f;->h:Z

    :cond_22
    sget-object v0, Landroidx/appcompat/app/f;->g:Ljava/lang/reflect/Field;

    if-nez v0, :cond_27

    return-void

    :cond_27
    const/4 v3, 0x0

    :try_start_28
    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_2c
    .catch Ljava/lang/IllegalAccessException; {:try_start_28 .. :try_end_2c} :catch_2f

    goto/32 :goto_37

    :catch_2f
    move-exception p0

    const-string/jumbo v0, "Could not retrieve value from Resources#mResourcesImpl"

    invoke-static {v2, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object p0, v3

    :goto_37
    if-nez p0, :cond_3a

    return-void

    :cond_3a
    sget-boolean v0, Landroidx/appcompat/app/f;->b:Z

    if-nez v0, :cond_5a

    :try_start_3e
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string/jumbo v4, "mDrawableCache"

    invoke-virtual {v0, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Landroidx/appcompat/app/f;->a:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_4e
    .catch Ljava/lang/NoSuchFieldException; {:try_start_3e .. :try_end_4e} :catch_51

    goto/32 :goto_58

    :catch_51
    move-exception v0

    const-string/jumbo v4, "Could not retrieve ResourcesImpl#mDrawableCache field"

    invoke-static {v2, v4, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_58
    sput-boolean v1, Landroidx/appcompat/app/f;->b:Z

    :cond_5a
    sget-object v0, Landroidx/appcompat/app/f;->a:Ljava/lang/reflect/Field;

    if-eqz v0, :cond_6c

    :try_start_5e
    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3
    :try_end_62
    .catch Ljava/lang/IllegalAccessException; {:try_start_5e .. :try_end_62} :catch_65

    goto/32 :goto_6c

    :catch_65
    move-exception p0

    const-string/jumbo v0, "Could not retrieve value from ResourcesImpl#mDrawableCache"

    invoke-static {v2, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_6c
    :goto_6c
    if-eqz v3, :cond_71

    invoke-static {v3}, Landroidx/appcompat/app/f;->c(Ljava/lang/Object;)V

    :cond_71
    return-void
.end method

.method private static c(Ljava/lang/Object;)V
    .registers 5

    sget-boolean v0, Landroidx/appcompat/app/f;->d:Z

    const/4 v1, 0x1

    const-string/jumbo v2, "ResourcesFlusher"

    if-nez v0, :cond_1d

    :try_start_8
    const-string/jumbo v0, "android.content.res.ThemedResourceCache"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Landroidx/appcompat/app/f;->c:Ljava/lang/Class;
    :try_end_11
    .catch Ljava/lang/ClassNotFoundException; {:try_start_8 .. :try_end_11} :catch_14

    goto/32 :goto_1b

    :catch_14
    move-exception v0

    const-string/jumbo v3, "Could not find ThemedResourceCache class"

    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_1b
    sput-boolean v1, Landroidx/appcompat/app/f;->d:Z

    :cond_1d
    sget-object v0, Landroidx/appcompat/app/f;->c:Ljava/lang/Class;

    if-nez v0, :cond_22

    return-void

    :cond_22
    sget-boolean v3, Landroidx/appcompat/app/f;->f:Z

    if-nez v3, :cond_3e

    :try_start_26
    const-string/jumbo v3, "mUnthemedEntries"

    invoke-virtual {v0, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    sput-object v0, Landroidx/appcompat/app/f;->e:Ljava/lang/reflect/Field;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V
    :try_end_32
    .catch Ljava/lang/NoSuchFieldException; {:try_start_26 .. :try_end_32} :catch_35

    goto/32 :goto_3c

    :catch_35
    move-exception v0

    const-string/jumbo v3, "Could not retrieve ThemedResourceCache#mUnthemedEntries field"

    invoke-static {v2, v3, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_3c
    sput-boolean v1, Landroidx/appcompat/app/f;->f:Z

    :cond_3e
    sget-object v0, Landroidx/appcompat/app/f;->e:Ljava/lang/reflect/Field;

    if-nez v0, :cond_43

    return-void

    :cond_43
    const/4 v1, 0x0

    :try_start_44
    invoke-virtual {v0, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/util/LongSparseArray;
    :try_end_4a
    .catch Ljava/lang/IllegalAccessException; {:try_start_44 .. :try_end_4a} :catch_4e

    move-object v1, p0

    goto/32 :goto_55

    :catch_4e
    move-exception p0

    const-string/jumbo v0, "Could not retrieve value from ThemedResourceCache#mUnthemedEntries"

    invoke-static {v2, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_55
    if-eqz v1, :cond_5a

    invoke-virtual {v1}, Landroid/util/LongSparseArray;->clear()V

    :cond_5a
    return-void
.end method
