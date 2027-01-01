.class public Lh2/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh2/e$b;
    }
.end annotation


# static fields
.field private static final f:Lh2/e$b;


# instance fields
.field private final a:Ln1/b;

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh2/d;",
            ">;"
        }
    .end annotation
.end field

.field private c:Z

.field private final d:[I

.field private final e:Lg1/t;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lh2/e$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lh2/e$b;-><init>(Lh2/e$a;)V

    sput-object v0, Lh2/e;->f:Lh2/e$b;

    return-void
.end method

.method public constructor <init>(Ln1/b;Lg1/t;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh2/e;->a:Ln1/b;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lh2/e;->b:Ljava/util/List;

    const/4 p1, 0x5

    new-array p1, p1, [I

    iput-object p1, p0, Lh2/e;->d:[I

    iput-object p2, p0, Lh2/e;->e:Lg1/t;

    return-void
.end method

.method private static a([II)F
    .registers 3

    const/4 v0, 0x4

    aget v0, p0, v0

    sub-int/2addr p1, v0

    const/4 v0, 0x3

    aget v0, p0, v0

    sub-int/2addr p1, v0

    int-to-float p1, p1

    const/4 v0, 0x2

    aget p0, p0, v0

    int-to-float p0, p0

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p0, v0

    sub-float/2addr p1, p0

    return p1
.end method

.method private b(II)Z
    .registers 13

    invoke-direct {p0}, Lh2/e;->k()[I

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    :goto_6
    const/4 v3, 0x2

    const/4 v4, 0x1

    if-lt p1, v2, :cond_22

    if-lt p2, v2, :cond_22

    iget-object v5, p0, Lh2/e;->a:Ln1/b;

    sub-int v6, p2, v2

    sub-int v7, p1, v2

    invoke-virtual {v5, v6, v7}, Ln1/b;->e(II)Z

    move-result v5

    if-eqz v5, :cond_22

    aget v5, v0, v3

    add-int/2addr v5, v4

    aput v5, v0, v3

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_6

    :cond_22
    aget v5, v0, v3

    if-nez v5, :cond_27

    return v1

    :cond_27
    :goto_27
    if-lt p1, v2, :cond_41

    if-lt p2, v2, :cond_41

    iget-object v5, p0, Lh2/e;->a:Ln1/b;

    sub-int v6, p2, v2

    sub-int v7, p1, v2

    invoke-virtual {v5, v6, v7}, Ln1/b;->e(II)Z

    move-result v5

    if-nez v5, :cond_41

    aget v5, v0, v4

    add-int/2addr v5, v4

    aput v5, v0, v4

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_27

    :cond_41
    aget v5, v0, v4

    if-nez v5, :cond_46

    return v1

    :cond_46
    :goto_46
    if-lt p1, v2, :cond_60

    if-lt p2, v2, :cond_60

    iget-object v5, p0, Lh2/e;->a:Ln1/b;

    sub-int v6, p2, v2

    sub-int v7, p1, v2

    invoke-virtual {v5, v6, v7}, Ln1/b;->e(II)Z

    move-result v5

    if-eqz v5, :cond_60

    aget v5, v0, v1

    add-int/2addr v5, v4

    aput v5, v0, v1

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_46

    :cond_60
    aget v2, v0, v1

    if-nez v2, :cond_65

    return v1

    :cond_65
    iget-object v2, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v2}, Ln1/b;->h()I

    move-result v2

    iget-object v5, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v5}, Ln1/b;->l()I

    move-result v5

    move v6, v4

    :goto_72
    add-int v7, p1, v6

    if-ge v7, v2, :cond_8c

    add-int v8, p2, v6

    if-ge v8, v5, :cond_8c

    iget-object v9, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v9, v8, v7}, Ln1/b;->e(II)Z

    move-result v7

    if-eqz v7, :cond_8c

    aget v7, v0, v3

    add-int/2addr v7, v4

    aput v7, v0, v3

    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_72

    :cond_8c
    :goto_8c
    add-int v3, p1, v6

    const/4 v7, 0x3

    if-ge v3, v2, :cond_a7

    add-int v8, p2, v6

    if-ge v8, v5, :cond_a7

    iget-object v9, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v9, v8, v3}, Ln1/b;->e(II)Z

    move-result v3

    if-nez v3, :cond_a7

    aget v3, v0, v7

    add-int/2addr v3, v4

    aput v3, v0, v7

    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_8c

    :cond_a7
    aget v3, v0, v7

    if-nez v3, :cond_ac

    return v1

    :cond_ac
    :goto_ac
    add-int v3, p1, v6

    const/4 v7, 0x4

    if-ge v3, v2, :cond_c7

    add-int v8, p2, v6

    if-ge v8, v5, :cond_c7

    iget-object v9, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v9, v8, v3}, Ln1/b;->e(II)Z

    move-result v3

    if-eqz v3, :cond_c7

    aget v3, v0, v7

    add-int/2addr v3, v4

    aput v3, v0, v7

    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_ac

    :cond_c7
    aget p1, v0, v7

    if-nez p1, :cond_cc

    return v1

    :cond_cc
    invoke-static {v0}, Lh2/e;->j([I)Z

    move-result p1

    return p1
.end method

.method private c(IIII)F
    .registers 15

    iget-object v0, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v0}, Ln1/b;->l()I

    move-result v1

    invoke-direct {p0}, Lh2/e;->k()[I

    move-result-object v2

    move v3, p1

    :goto_b
    const/4 v4, 0x2

    const/4 v5, 0x1

    if-ltz v3, :cond_1f

    invoke-virtual {v0, v3, p2}, Ln1/b;->e(II)Z

    move-result v6

    if-eqz v6, :cond_1f

    aget v6, v2, v4

    add-int/2addr v6, v5

    aput v6, v2, v4

    add-int/lit8 v3, v3, -0x1

    goto/32 :goto_b

    :cond_1f
    const/high16 v6, 0x7fc00000    # Float.NaN

    if-gez v3, :cond_24

    return v6

    :cond_24
    :goto_24
    if-ltz v3, :cond_3a

    invoke-virtual {v0, v3, p2}, Ln1/b;->e(II)Z

    move-result v7

    if-nez v7, :cond_3a

    aget v7, v2, v5

    if-gt v7, p3, :cond_3a

    aget v7, v2, v5

    add-int/2addr v7, v5

    aput v7, v2, v5

    add-int/lit8 v3, v3, -0x1

    goto/32 :goto_24

    :cond_3a
    if-ltz v3, :cond_d4

    aget v7, v2, v5

    if-le v7, p3, :cond_43

    goto/32 :goto_d4

    :cond_43
    :goto_43
    const/4 v7, 0x0

    if-ltz v3, :cond_5a

    invoke-virtual {v0, v3, p2}, Ln1/b;->e(II)Z

    move-result v8

    if-eqz v8, :cond_5a

    aget v8, v2, v7

    if-gt v8, p3, :cond_5a

    aget v8, v2, v7

    add-int/2addr v8, v5

    aput v8, v2, v7

    add-int/lit8 v3, v3, -0x1

    goto/32 :goto_43

    :cond_5a
    aget v3, v2, v7

    if-le v3, p3, :cond_5f

    return v6

    :cond_5f
    add-int/2addr p1, v5

    :goto_60
    if-ge p1, v1, :cond_72

    invoke-virtual {v0, p1, p2}, Ln1/b;->e(II)Z

    move-result v3

    if-eqz v3, :cond_72

    aget v3, v2, v4

    add-int/2addr v3, v5

    aput v3, v2, v4

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_60

    :cond_72
    if-ne p1, v1, :cond_75

    return v6

    :cond_75
    :goto_75
    const/4 v3, 0x3

    if-ge p1, v1, :cond_8c

    invoke-virtual {v0, p1, p2}, Ln1/b;->e(II)Z

    move-result v8

    if-nez v8, :cond_8c

    aget v8, v2, v3

    if-ge v8, p3, :cond_8c

    aget v8, v2, v3

    add-int/2addr v8, v5

    aput v8, v2, v3

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_75

    :cond_8c
    if-eq p1, v1, :cond_d4

    aget v8, v2, v3

    if-lt v8, p3, :cond_95

    goto/32 :goto_d4

    :cond_95
    :goto_95
    const/4 v8, 0x4

    if-ge p1, v1, :cond_ac

    invoke-virtual {v0, p1, p2}, Ln1/b;->e(II)Z

    move-result v9

    if-eqz v9, :cond_ac

    aget v9, v2, v8

    if-ge v9, p3, :cond_ac

    aget v9, v2, v8

    add-int/2addr v9, v5

    aput v9, v2, v8

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_95

    :cond_ac
    aget p2, v2, v8

    if-lt p2, p3, :cond_b1

    return v6

    :cond_b1
    aget p2, v2, v7

    aget p3, v2, v5

    add-int/2addr p2, p3

    aget p3, v2, v4

    add-int/2addr p2, p3

    aget p3, v2, v3

    add-int/2addr p2, p3

    aget p3, v2, v8

    add-int/2addr p2, p3

    sub-int/2addr p2, p4

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    mul-int/lit8 p2, p2, 0x5

    if-lt p2, p4, :cond_c9

    return v6

    :cond_c9
    invoke-static {v2}, Lh2/e;->i([I)Z

    move-result p2

    if-eqz p2, :cond_d4

    invoke-static {v2, p1}, Lh2/e;->a([II)F

    move-result p1

    return p1

    :cond_d4
    :goto_d4
    return v6
.end method

.method private d(IIII)F
    .registers 15

    iget-object v0, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v0}, Ln1/b;->h()I

    move-result v1

    invoke-direct {p0}, Lh2/e;->k()[I

    move-result-object v2

    move v3, p1

    :goto_b
    const/4 v4, 0x2

    const/4 v5, 0x1

    if-ltz v3, :cond_1f

    invoke-virtual {v0, p2, v3}, Ln1/b;->e(II)Z

    move-result v6

    if-eqz v6, :cond_1f

    aget v6, v2, v4

    add-int/2addr v6, v5

    aput v6, v2, v4

    add-int/lit8 v3, v3, -0x1

    goto/32 :goto_b

    :cond_1f
    const/high16 v6, 0x7fc00000    # Float.NaN

    if-gez v3, :cond_24

    return v6

    :cond_24
    :goto_24
    if-ltz v3, :cond_3a

    invoke-virtual {v0, p2, v3}, Ln1/b;->e(II)Z

    move-result v7

    if-nez v7, :cond_3a

    aget v7, v2, v5

    if-gt v7, p3, :cond_3a

    aget v7, v2, v5

    add-int/2addr v7, v5

    aput v7, v2, v5

    add-int/lit8 v3, v3, -0x1

    goto/32 :goto_24

    :cond_3a
    if-ltz v3, :cond_d5

    aget v7, v2, v5

    if-le v7, p3, :cond_43

    goto/32 :goto_d5

    :cond_43
    :goto_43
    const/4 v7, 0x0

    if-ltz v3, :cond_5a

    invoke-virtual {v0, p2, v3}, Ln1/b;->e(II)Z

    move-result v8

    if-eqz v8, :cond_5a

    aget v8, v2, v7

    if-gt v8, p3, :cond_5a

    aget v8, v2, v7

    add-int/2addr v8, v5

    aput v8, v2, v7

    add-int/lit8 v3, v3, -0x1

    goto/32 :goto_43

    :cond_5a
    aget v3, v2, v7

    if-le v3, p3, :cond_5f

    return v6

    :cond_5f
    add-int/2addr p1, v5

    :goto_60
    if-ge p1, v1, :cond_72

    invoke-virtual {v0, p2, p1}, Ln1/b;->e(II)Z

    move-result v3

    if-eqz v3, :cond_72

    aget v3, v2, v4

    add-int/2addr v3, v5

    aput v3, v2, v4

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_60

    :cond_72
    if-ne p1, v1, :cond_75

    return v6

    :cond_75
    :goto_75
    const/4 v3, 0x3

    if-ge p1, v1, :cond_8c

    invoke-virtual {v0, p2, p1}, Ln1/b;->e(II)Z

    move-result v8

    if-nez v8, :cond_8c

    aget v8, v2, v3

    if-ge v8, p3, :cond_8c

    aget v8, v2, v3

    add-int/2addr v8, v5

    aput v8, v2, v3

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_75

    :cond_8c
    if-eq p1, v1, :cond_d5

    aget v8, v2, v3

    if-lt v8, p3, :cond_95

    goto/32 :goto_d5

    :cond_95
    :goto_95
    const/4 v8, 0x4

    if-ge p1, v1, :cond_ac

    invoke-virtual {v0, p2, p1}, Ln1/b;->e(II)Z

    move-result v9

    if-eqz v9, :cond_ac

    aget v9, v2, v8

    if-ge v9, p3, :cond_ac

    aget v9, v2, v8

    add-int/2addr v9, v5

    aput v9, v2, v8

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_95

    :cond_ac
    aget p2, v2, v8

    if-lt p2, p3, :cond_b1

    return v6

    :cond_b1
    aget p2, v2, v7

    aget p3, v2, v5

    add-int/2addr p2, p3

    aget p3, v2, v4

    add-int/2addr p2, p3

    aget p3, v2, v3

    add-int/2addr p2, p3

    aget p3, v2, v8

    add-int/2addr p2, p3

    sub-int/2addr p2, p4

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    mul-int/lit8 p2, p2, 0x5

    mul-int/2addr p4, v4

    if-lt p2, p4, :cond_ca

    return v6

    :cond_ca
    invoke-static {v2}, Lh2/e;->i([I)Z

    move-result p2

    if-eqz p2, :cond_d5

    invoke-static {v2, p1}, Lh2/e;->a([II)F

    move-result p1

    return p1

    :cond_d5
    :goto_d5
    return v6
.end method

.method protected static e([I)V
    .registers 2

    const/4 v0, 0x0

    invoke-static {p0, v0}, Ljava/util/Arrays;->fill([II)V

    return-void
.end method

.method protected static f([I)V
    .registers 7

    const/4 v0, 0x2

    aget v1, p0, v0

    const/4 v2, 0x0

    aput v1, p0, v2

    const/4 v1, 0x3

    aget v3, p0, v1

    const/4 v4, 0x1

    aput v3, p0, v4

    const/4 v3, 0x4

    aget v5, p0, v3

    aput v5, p0, v0

    aput v4, p0, v1

    aput v2, p0, v3

    return-void
.end method

.method private h()I
    .registers 8

    iget-object v0, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-gt v0, v2, :cond_b

    return v1

    :cond_b
    const/4 v0, 0x0

    iget-object v3, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_12
    :goto_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh2/d;

    invoke-virtual {v4}, Lh2/d;->h()I

    move-result v5

    const/4 v6, 0x2

    if-lt v5, v6, :cond_12

    if-nez v0, :cond_2b

    move-object v0, v4

    goto/32 :goto_12

    :cond_2b
    iput-boolean v2, p0, Lh2/e;->c:Z

    invoke-virtual {v0}, Lg1/s;->c()F

    move-result v1

    invoke-virtual {v4}, Lg1/s;->c()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-virtual {v0}, Lg1/s;->d()F

    move-result v0

    invoke-virtual {v4}, Lg1/s;->d()F

    move-result v2

    sub-float/2addr v0, v2

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    sub-float/2addr v1, v0

    float-to-int v0, v1

    div-int/2addr v0, v6

    return v0

    :cond_4b
    return v1
.end method

.method protected static i([I)Z
    .registers 8

    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_3
    const/4 v3, 0x5

    if-ge v1, v3, :cond_11

    aget v3, p0, v1

    if-nez v3, :cond_b

    return v0

    :cond_b
    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_3

    :cond_11
    const/4 v1, 0x7

    if-ge v2, v1, :cond_15

    return v0

    :cond_15
    int-to-float v1, v2

    const/high16 v2, 0x40e00000    # 7.0f

    div-float/2addr v1, v2

    const/high16 v2, 0x40000000    # 2.0f

    div-float v2, v1, v2

    aget v3, p0, v0

    int-to-float v3, v3

    sub-float v3, v1, v3

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpg-float v3, v3, v2

    if-gez v3, :cond_66

    const/4 v3, 0x1

    aget v4, p0, v3

    int-to-float v4, v4

    sub-float v4, v1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v2

    if-gez v4, :cond_66

    const/high16 v4, 0x40400000    # 3.0f

    mul-float v5, v1, v4

    const/4 v6, 0x2

    aget v6, p0, v6

    int-to-float v6, v6

    sub-float/2addr v5, v6

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    mul-float/2addr v4, v2

    cmpg-float v4, v5, v4

    if-gez v4, :cond_66

    const/4 v4, 0x3

    aget v4, p0, v4

    int-to-float v4, v4

    sub-float v4, v1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v2

    if-gez v4, :cond_66

    const/4 v4, 0x4

    aget p0, p0, v4

    int-to-float p0, p0

    sub-float/2addr v1, p0

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result p0

    cmpg-float p0, p0, v2

    if-gez p0, :cond_66

    return v3

    :cond_66
    return v0
.end method

.method protected static j([I)Z
    .registers 8

    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_3
    const/4 v3, 0x5

    if-ge v1, v3, :cond_11

    aget v3, p0, v1

    if-nez v3, :cond_b

    return v0

    :cond_b
    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_3

    :cond_11
    const/4 v1, 0x7

    if-ge v2, v1, :cond_15

    return v0

    :cond_15
    int-to-float v1, v2

    const/high16 v2, 0x40e00000    # 7.0f

    div-float/2addr v1, v2

    const v2, 0x3faa9fbe    # 1.333f

    div-float v2, v1, v2

    aget v3, p0, v0

    int-to-float v3, v3

    sub-float v3, v1, v3

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpg-float v3, v3, v2

    if-gez v3, :cond_67

    const/4 v3, 0x1

    aget v4, p0, v3

    int-to-float v4, v4

    sub-float v4, v1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v2

    if-gez v4, :cond_67

    const/high16 v4, 0x40400000    # 3.0f

    mul-float v5, v1, v4

    const/4 v6, 0x2

    aget v6, p0, v6

    int-to-float v6, v6

    sub-float/2addr v5, v6

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    mul-float/2addr v4, v2

    cmpg-float v4, v5, v4

    if-gez v4, :cond_67

    const/4 v4, 0x3

    aget v4, p0, v4

    int-to-float v4, v4

    sub-float v4, v1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v2

    if-gez v4, :cond_67

    const/4 v4, 0x4

    aget p0, p0, v4

    int-to-float p0, p0

    sub-float/2addr v1, p0

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result p0

    cmpg-float p0, p0, v2

    if-gez p0, :cond_67

    return v3

    :cond_67
    return v0
.end method

.method private k()[I
    .registers 2

    iget-object v0, p0, Lh2/e;->d:[I

    invoke-static {v0}, Lh2/e;->e([I)V

    iget-object v0, p0, Lh2/e;->d:[I

    return-object v0
.end method

.method private m()Z
    .registers 10

    iget-object v0, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iget-object v1, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v5, v2

    move v4, v3

    :cond_10
    :goto_10
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lh2/d;

    invoke-virtual {v6}, Lh2/d;->h()I

    move-result v7

    const/4 v8, 0x2

    if-lt v7, v8, :cond_10

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v6}, Lh2/d;->i()F

    move-result v6

    add-float/2addr v5, v6

    goto/32 :goto_10

    :cond_2d
    const/4 v1, 0x3

    if-ge v4, v1, :cond_31

    return v3

    :cond_31
    int-to-float v0, v0

    div-float v0, v5, v0

    iget-object v1, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_53

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh2/d;

    invoke-virtual {v4}, Lh2/d;->i()F

    move-result v4

    sub-float/2addr v4, v0

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    add-float/2addr v2, v4

    goto/32 :goto_3a

    :cond_53
    const v0, 0x3d4ccccd    # 0.05f

    mul-float/2addr v5, v0

    cmpg-float v0, v2, v5

    if-gtz v0, :cond_5d

    const/4 v0, 0x1

    return v0

    :cond_5d
    return v3
.end method

.method private n()[Lh2/d;
    .registers 27

    move-object/from16 v0, p0

    iget-object v1, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x3

    if-lt v1, v2, :cond_e3

    iget-object v1, v0, Lh2/e;->b:Ljava/util/List;

    sget-object v3, Lh2/e;->f:Lh2/e$b;

    invoke-interface {v1, v3}, Ljava/util/List;->sort(Ljava/util/Comparator;)V

    new-array v1, v2, [Lh2/d;

    const/4 v2, 0x0

    move v5, v2

    const-wide v6, 0x7fefffffffffffffL    # Double.MAX_VALUE

    :cond_1b
    iget-object v8, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    const/4 v9, 0x2

    sub-int/2addr v8, v9

    if-ge v5, v8, :cond_d4

    iget-object v8, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v8, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lh2/d;

    invoke-virtual {v8}, Lh2/d;->i()F

    move-result v10

    add-int/lit8 v5, v5, 0x1

    move v11, v5

    :cond_34
    iget-object v12, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v12

    const/4 v13, 0x1

    sub-int/2addr v12, v13

    if-ge v11, v12, :cond_1b

    iget-object v12, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lh2/d;

    invoke-static {v8, v12}, Lh2/e;->o(Lh2/d;Lh2/d;)D

    move-result-wide v14

    add-int/lit8 v11, v11, 0x1

    move v3, v11

    :goto_4d
    iget-object v4, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_34

    iget-object v4, v0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh2/d;

    invoke-virtual {v4}, Lh2/d;->i()F

    move-result v16

    const v17, 0x3fb33333    # 1.4f

    mul-float v17, v17, v10

    cmpl-float v16, v16, v17

    if-gtz v16, :cond_cf

    invoke-static {v12, v4}, Lh2/e;->o(Lh2/d;Lh2/d;)D

    move-result-wide v16

    invoke-static {v8, v4}, Lh2/e;->o(Lh2/d;Lh2/d;)D

    move-result-wide v18

    cmpg-double v20, v14, v16

    if-gez v20, :cond_93

    cmpl-double v20, v16, v18

    if-lez v20, :cond_88

    cmpg-double v20, v14, v18

    if-gez v20, :cond_83

    move-wide/from16 v20, v14

    goto/32 :goto_af

    :cond_83
    move-wide/from16 v20, v18

    goto/32 :goto_9f

    :cond_88
    move-wide/from16 v20, v14

    move-wide/from16 v24, v16

    move-wide/from16 v16, v18

    move-wide/from16 v18, v24

    goto/32 :goto_af

    :cond_93
    cmpg-double v20, v16, v18

    if-gez v20, :cond_a9

    cmpg-double v20, v14, v18

    if-gez v20, :cond_a4

    move-wide/from16 v20, v16

    move-wide/from16 v16, v18

    :goto_9f
    move-wide/from16 v18, v14

    goto/32 :goto_af

    :cond_a4
    move-wide/from16 v20, v16

    goto/32 :goto_ad

    :cond_a9
    move-wide/from16 v20, v18

    move-wide/from16 v18, v16

    :goto_ad
    move-wide/from16 v16, v14

    :goto_af
    const-wide/high16 v22, 0x4000000000000000L    # 2.0

    mul-double v18, v18, v22

    sub-double v18, v16, v18

    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->abs(D)D

    move-result-wide v18

    mul-double v20, v20, v22

    sub-double v16, v16, v20

    invoke-static/range {v16 .. v17}, Ljava/lang/Math;->abs(D)D

    move-result-wide v16

    add-double v18, v18, v16

    cmpg-double v16, v18, v6

    if-gez v16, :cond_cf

    aput-object v8, v1, v2

    aput-object v12, v1, v13

    aput-object v4, v1, v9

    move-wide/from16 v6, v18

    :cond_cf
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_4d

    :cond_d4
    const-wide v3, 0x7fefffffffffffffL    # Double.MAX_VALUE

    cmpl-double v2, v6, v3

    if-eqz v2, :cond_de

    return-object v1

    :cond_de
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object v1

    throw v1

    :cond_e3
    invoke-static {}, Lg1/m;->a()Lg1/m;

    move-result-object v1

    throw v1
.end method

.method private static o(Lh2/d;Lh2/d;)D
    .registers 4

    invoke-virtual {p0}, Lg1/s;->c()F

    move-result v0

    invoke-virtual {p1}, Lg1/s;->c()F

    move-result v1

    sub-float/2addr v0, v1

    float-to-double v0, v0

    invoke-virtual {p0}, Lg1/s;->d()F

    move-result p0

    invoke-virtual {p1}, Lg1/s;->d()F

    move-result p1

    sub-float/2addr p0, p1

    float-to-double p0, p0

    mul-double/2addr v0, v0

    mul-double/2addr p0, p0

    add-double/2addr v0, p0

    return-wide v0
.end method


# virtual methods
.method final g(Ljava/util/Map;)Lh2/f;
    .registers 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lg1/e;",
            "*>;)",
            "Lh2/f;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_10

    sget-object v2, Lg1/e;->f:Lg1/e;

    invoke-interface {p1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_10

    move p1, v1

    goto/32 :goto_11

    :cond_10
    move p1, v0

    :goto_11
    iget-object v2, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v2}, Ln1/b;->h()I

    move-result v2

    iget-object v3, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v3}, Ln1/b;->l()I

    move-result v3

    mul-int/lit8 v4, v2, 0x3

    div-int/lit16 v4, v4, 0x184

    const/4 v5, 0x3

    if-lt v4, v5, :cond_26

    if-eqz p1, :cond_27

    :cond_26
    move v4, v5

    :cond_27
    const/4 p1, 0x5

    new-array p1, p1, [I

    add-int/lit8 v6, v4, -0x1

    move v7, v0

    :goto_2d
    if-ge v6, v2, :cond_b8

    if-nez v7, :cond_b8

    invoke-static {p1}, Lh2/e;->e([I)V

    move v8, v0

    move v9, v8

    :goto_36
    if-ge v8, v3, :cond_9e

    iget-object v10, p0, Lh2/e;->a:Ln1/b;

    invoke-virtual {v10, v8, v6}, Ln1/b;->e(II)Z

    move-result v10

    const/4 v11, 0x2

    if-eqz v10, :cond_4f

    and-int/lit8 v10, v9, 0x1

    if-ne v10, v1, :cond_47

    add-int/lit8 v9, v9, 0x1

    :cond_47
    aget v10, p1, v9

    add-int/2addr v10, v1

    aput v10, p1, v9

    goto/32 :goto_9a

    :cond_4f
    and-int/lit8 v10, v9, 0x1

    if-nez v10, :cond_95

    const/4 v10, 0x4

    if-ne v9, v10, :cond_8b

    invoke-static {p1}, Lh2/e;->i([I)Z

    move-result v9

    if-eqz v9, :cond_84

    invoke-virtual {p0, p1, v6, v8}, Lh2/e;->l([III)Z

    move-result v9

    if-eqz v9, :cond_84

    iget-boolean v4, p0, Lh2/e;->c:Z

    if-eqz v4, :cond_6d

    invoke-direct {p0}, Lh2/e;->m()Z

    move-result v7

    goto/32 :goto_7c

    :cond_6d
    invoke-direct {p0}, Lh2/e;->h()I

    move-result v4

    aget v9, p1, v11

    if-le v4, v9, :cond_7c

    aget v8, p1, v11

    sub-int/2addr v4, v8

    sub-int/2addr v4, v11

    add-int/2addr v6, v4

    add-int/lit8 v8, v3, -0x1

    :cond_7c
    :goto_7c
    invoke-static {p1}, Lh2/e;->e([I)V

    move v9, v0

    move v4, v11

    goto/32 :goto_9a

    :cond_84
    invoke-static {p1}, Lh2/e;->f([I)V

    move v9, v5

    goto/32 :goto_9a

    :cond_8b
    add-int/lit8 v9, v9, 0x1

    aget v10, p1, v9

    add-int/2addr v10, v1

    aput v10, p1, v9

    goto/32 :goto_9a

    :cond_95
    aget v10, p1, v9

    add-int/2addr v10, v1

    aput v10, p1, v9

    :goto_9a
    add-int/2addr v8, v1

    goto/32 :goto_36

    :cond_9e
    invoke-static {p1}, Lh2/e;->i([I)Z

    move-result v8

    if-eqz v8, :cond_b4

    invoke-virtual {p0, p1, v6, v3}, Lh2/e;->l([III)Z

    move-result v8

    if-eqz v8, :cond_b4

    aget v4, p1, v0

    iget-boolean v8, p0, Lh2/e;->c:Z

    if-eqz v8, :cond_b4

    invoke-direct {p0}, Lh2/e;->m()Z

    move-result v7

    :cond_b4
    add-int/2addr v6, v4

    goto/32 :goto_2d

    :cond_b8
    invoke-direct {p0}, Lh2/e;->n()[Lh2/d;

    move-result-object p1

    invoke-static {p1}, Lg1/s;->e([Lg1/s;)V

    new-instance v0, Lh2/f;

    invoke-direct {v0, p1}, Lh2/f;-><init>([Lh2/d;)V

    return-object v0
.end method

.method protected final l([III)Z
    .registers 9

    const/4 v0, 0x0

    aget v1, p1, v0

    const/4 v2, 0x1

    aget v3, p1, v2

    add-int/2addr v1, v3

    const/4 v3, 0x2

    aget v4, p1, v3

    add-int/2addr v1, v4

    const/4 v4, 0x3

    aget v4, p1, v4

    add-int/2addr v1, v4

    const/4 v4, 0x4

    aget v4, p1, v4

    add-int/2addr v1, v4

    invoke-static {p1, p3}, Lh2/e;->a([II)F

    move-result p3

    float-to-int p3, p3

    aget v4, p1, v3

    invoke-direct {p0, p2, p3, v4, v1}, Lh2/e;->d(IIII)F

    move-result p2

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_79

    float-to-int v4, p2

    aget p1, p1, v3

    invoke-direct {p0, p3, v4, p1, v1}, Lh2/e;->c(IIII)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p3

    if-nez p3, :cond_79

    float-to-int p3, p1

    invoke-direct {p0, v4, p3}, Lh2/e;->b(II)Z

    move-result p3

    if-eqz p3, :cond_79

    int-to-float p3, v1

    const/high16 v1, 0x40e00000    # 7.0f

    div-float/2addr p3, v1

    move v1, v0

    :goto_3d
    iget-object v3, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ge v1, v3, :cond_65

    iget-object v3, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh2/d;

    invoke-virtual {v3, p3, p2, p1}, Lh2/d;->f(FFF)Z

    move-result v4

    if-eqz v4, :cond_60

    iget-object v0, p0, Lh2/e;->b:Ljava/util/List;

    invoke-virtual {v3, p2, p1, p3}, Lh2/d;->g(FFF)Lh2/d;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    move v0, v2

    goto/32 :goto_65

    :cond_60
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_3d

    :cond_65
    :goto_65
    if-nez v0, :cond_78

    new-instance v0, Lh2/d;

    invoke-direct {v0, p1, p2, p3}, Lh2/d;-><init>(FFF)V

    iget-object p1, p0, Lh2/e;->b:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lh2/e;->e:Lg1/t;

    if-eqz p1, :cond_78

    invoke-interface {p1, v0}, Lg1/t;->a(Lg1/s;)V

    :cond_78
    return v2

    :cond_79
    return v0
.end method
