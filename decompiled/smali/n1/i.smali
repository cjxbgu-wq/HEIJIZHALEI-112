.class public abstract Ln1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Ln1/i;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Ln1/f;

    invoke-direct {v0}, Ln1/f;-><init>()V

    sput-object v0, Ln1/i;->a:Ln1/i;

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method protected static a(Ln1/b;[F)V
    .registers 12

    invoke-virtual {p0}, Ln1/b;->l()I

    move-result v0

    invoke-virtual {p0}, Ln1/b;->h()I

    move-result p0

    array-length v1, p1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    const/4 v3, 0x0

    move v5, v2

    move v4, v3

    :goto_e
    const/4 v6, 0x0

    const/4 v7, -0x1

    if-ge v4, v1, :cond_53

    if-eqz v5, :cond_53

    aget v5, p1, v4

    float-to-int v5, v5

    add-int/lit8 v8, v4, 0x1

    aget v9, p1, v8

    float-to-int v9, v9

    if-lt v5, v7, :cond_4e

    if-gt v5, v0, :cond_4e

    if-lt v9, v7, :cond_4e

    if-gt v9, p0, :cond_4e

    if-ne v5, v7, :cond_2c

    aput v6, p1, v4

    :goto_28
    move v5, v2

    goto/32 :goto_37

    :cond_2c
    if-ne v5, v0, :cond_36

    add-int/lit8 v5, v0, -0x1

    int-to-float v5, v5

    aput v5, p1, v4

    goto/32 :goto_28

    :cond_36
    move v5, v3

    :goto_37
    if-ne v9, v7, :cond_3f

    aput v6, p1, v8

    :goto_3b
    move v5, v2

    goto/32 :goto_49

    :cond_3f
    if-ne v9, p0, :cond_49

    add-int/lit8 v5, p0, -0x1

    int-to-float v5, v5

    aput v5, p1, v8

    goto/32 :goto_3b

    :cond_49
    :goto_49
    add-int/lit8 v4, v4, 0x2

    goto/32 :goto_e

    :cond_4e
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0

    :cond_53
    array-length v1, p1

    add-int/lit8 v1, v1, -0x2

    move v4, v2

    :goto_57
    if-ltz v1, :cond_9a

    if-eqz v4, :cond_9a

    aget v4, p1, v1

    float-to-int v4, v4

    add-int/lit8 v5, v1, 0x1

    aget v8, p1, v5

    float-to-int v8, v8

    if-lt v4, v7, :cond_95

    if-gt v4, v0, :cond_95

    if-lt v8, v7, :cond_95

    if-gt v8, p0, :cond_95

    if-ne v4, v7, :cond_73

    aput v6, p1, v1

    :goto_6f
    move v4, v2

    goto/32 :goto_7e

    :cond_73
    if-ne v4, v0, :cond_7d

    add-int/lit8 v4, v0, -0x1

    int-to-float v4, v4

    aput v4, p1, v1

    goto/32 :goto_6f

    :cond_7d
    move v4, v3

    :goto_7e
    if-ne v8, v7, :cond_86

    aput v6, p1, v5

    :goto_82
    move v4, v2

    goto/32 :goto_90

    :cond_86
    if-ne v8, p0, :cond_90

    add-int/lit8 v4, p0, -0x1

    int-to-float v4, v4

    aput v4, p1, v5

    goto/32 :goto_82

    :cond_90
    :goto_90
    add-int/lit8 v1, v1, -0x2

    goto/32 :goto_57

    :cond_95
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object p0

    throw p0

    :cond_9a
    return-void
.end method

.method public static b()Ln1/i;
    .registers 1

    sget-object v0, Ln1/i;->a:Ln1/i;

    return-object v0
.end method


# virtual methods
.method public abstract c(Ln1/b;IIFFFFFFFFFFFFFFFF)Ln1/b;
.end method

.method public abstract d(Ln1/b;IILn1/k;)Ln1/b;
.end method
