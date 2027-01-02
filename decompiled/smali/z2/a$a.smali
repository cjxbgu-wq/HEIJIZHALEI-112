.class final Lz2/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field public static final a:Lz2/a$a;

.field public static final b:Ljava/lang/reflect/Method;

.field public static final c:Ljava/lang/reflect/Method;


# direct methods
.method static constructor <clinit>()V
    .registers 9

    new-instance v0, Lz2/a$a;

    invoke-direct {v0}, Lz2/a$a;-><init>()V

    sput-object v0, Lz2/a$a;->a:Lz2/a$a;

    const-class v0, Ljava/lang/Throwable;

    invoke-virtual {v0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-static {v1}, Le3/f;->b(Ljava/lang/Object;)V

    array-length v2, v1

    const/4 v3, 0x0

    move v4, v3

    :goto_13
    const/4 v5, 0x0

    if-ge v4, v2, :cond_48

    aget-object v6, v1, v4

    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v7

    const-string/jumbo v8, "addSuppressed"

    invoke-static {v7, v8}, Le3/f;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3d

    invoke-virtual {v6}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v7

    const-string/jumbo v8, "getParameterTypes(...)"

    invoke-static {v7, v8}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, Lv2/f;->u([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7, v0}, Le3/f;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3d

    const/4 v7, 0x1

    goto/32 :goto_3e

    :cond_3d
    move v7, v3

    :goto_3e
    if-eqz v7, :cond_43

    goto/32 :goto_49

    :cond_43
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_13

    :cond_48
    move-object v6, v5

    :goto_49
    sput-object v6, Lz2/a$a;->b:Ljava/lang/reflect/Method;

    array-length v0, v1

    :goto_4c
    if-ge v3, v0, :cond_66

    aget-object v2, v1, v3

    invoke-virtual {v2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v4

    const-string/jumbo v6, "getSuppressed"

    invoke-static {v4, v6}, Le3/f;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_61

    move-object v5, v2

    goto/32 :goto_66

    :cond_61
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_4c

    :cond_66
    :goto_66
    sput-object v5, Lz2/a$a;->c:Ljava/lang/reflect/Method;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
