.class public Lc0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc0/c$c;
    }
.end annotation


# static fields
.field private static final w:Landroid/view/animation/Interpolator;


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:[F

.field private e:[F

.field private f:[F

.field private g:[F

.field private h:[I

.field private i:[I

.field private j:[I

.field private k:I

.field private l:Landroid/view/VelocityTracker;

.field private m:F

.field private n:F

.field private o:I

.field private p:I

.field private q:Landroid/widget/OverScroller;

.field private final r:Lc0/c$c;

.field private s:Landroid/view/View;

.field private t:Z

.field private final u:Landroid/view/ViewGroup;

.field private final v:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    new-instance v0, Lc0/c$a;

    invoke-direct {v0}, Lc0/c$a;-><init>()V

    sput-object v0, Lc0/c;->w:Landroid/view/animation/Interpolator;

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Landroid/view/ViewGroup;Lc0/c$c;)V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lc0/c;->c:I

    new-instance v0, Lc0/c$b;

    invoke-direct {v0, p0}, Lc0/c$b;-><init>(Lc0/c;)V

    iput-object v0, p0, Lc0/c;->v:Ljava/lang/Runnable;

    if-eqz p2, :cond_52

    if-eqz p3, :cond_4a

    iput-object p2, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    iput-object p3, p0, Lc0/c;->r:Lc0/c$c;

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p3

    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p3

    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    const/high16 v0, 0x41a00000    # 20.0f

    mul-float/2addr p3, v0

    const/high16 v0, 0x3f000000    # 0.5f

    add-float/2addr p3, v0

    float-to-int p3, p3

    iput p3, p0, Lc0/c;->o:I

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p3

    iput p3, p0, Lc0/c;->b:I

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMaximumFlingVelocity()I

    move-result p3

    int-to-float p3, p3

    iput p3, p0, Lc0/c;->m:F

    invoke-virtual {p2}, Landroid/view/ViewConfiguration;->getScaledMinimumFlingVelocity()I

    move-result p2

    int-to-float p2, p2

    iput p2, p0, Lc0/c;->n:F

    new-instance p2, Landroid/widget/OverScroller;

    sget-object p3, Lc0/c;->w:Landroid/view/animation/Interpolator;

    invoke-direct {p2, p1, p3}, Landroid/widget/OverScroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    iput-object p2, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    return-void

    :cond_4a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Callback may not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_52
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Parent view may not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private A()V
    .registers 5

    iget-object v0, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    iget v1, p0, Lc0/c;->m:F

    const/16 v2, 0x3e8

    invoke-virtual {v0, v2, v1}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    iget-object v0, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    iget v1, p0, Lc0/c;->c:I

    invoke-virtual {v0, v1}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    move-result v0

    iget v1, p0, Lc0/c;->n:F

    iget v2, p0, Lc0/c;->m:F

    invoke-direct {p0, v0, v1, v2}, Lc0/c;->e(FFF)F

    move-result v0

    iget-object v1, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    iget v2, p0, Lc0/c;->c:I

    invoke-virtual {v1, v2}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    move-result v1

    iget v2, p0, Lc0/c;->n:F

    iget v3, p0, Lc0/c;->m:F

    invoke-direct {p0, v1, v2, v3}, Lc0/c;->e(FFF)F

    move-result v1

    invoke-direct {p0, v0, v1}, Lc0/c;->n(FF)V

    return-void
.end method

.method private B(FFI)V
    .registers 6

    const/4 v0, 0x1

    invoke-direct {p0, p1, p2, p3, v0}, Lc0/c;->c(FFII)Z

    move-result v0

    const/4 v1, 0x4

    invoke-direct {p0, p2, p1, p3, v1}, Lc0/c;->c(FFII)Z

    move-result v1

    if-eqz v1, :cond_e

    or-int/lit8 v0, v0, 0x4

    :cond_e
    const/4 v1, 0x2

    invoke-direct {p0, p1, p2, p3, v1}, Lc0/c;->c(FFII)Z

    move-result v1

    if-eqz v1, :cond_17

    or-int/lit8 v0, v0, 0x2

    :cond_17
    const/16 v1, 0x8

    invoke-direct {p0, p2, p1, p3, v1}, Lc0/c;->c(FFII)Z

    move-result p1

    if-eqz p1, :cond_21

    or-int/lit8 v0, v0, 0x8

    :cond_21
    if-eqz v0, :cond_2f

    iget-object p1, p0, Lc0/c;->i:[I

    aget p2, p1, p3

    or-int/2addr p2, v0

    aput p2, p1, p3

    iget-object p1, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {p1, v0, p3}, Lc0/c$c;->f(II)V

    :cond_2f
    return-void
.end method

.method private C(FFI)V
    .registers 6

    invoke-direct {p0, p3}, Lc0/c;->q(I)V

    iget-object v0, p0, Lc0/c;->d:[F

    iget-object v1, p0, Lc0/c;->f:[F

    aput p1, v1, p3

    aput p1, v0, p3

    iget-object v0, p0, Lc0/c;->e:[F

    iget-object v1, p0, Lc0/c;->g:[F

    aput p2, v1, p3

    aput p2, v0, p3

    iget-object v0, p0, Lc0/c;->h:[I

    float-to-int p1, p1

    float-to-int p2, p2

    invoke-direct {p0, p1, p2}, Lc0/c;->t(II)I

    move-result p1

    aput p1, v0, p3

    iget p1, p0, Lc0/c;->k:I

    const/4 p2, 0x1

    shl-int/2addr p2, p3

    or-int/2addr p1, p2

    iput p1, p0, Lc0/c;->k:I

    return-void
.end method

.method private D(Landroid/view/MotionEvent;)V
    .registers 8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_5
    if-ge v1, v0, :cond_29

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    invoke-direct {p0, v2}, Lc0/c;->x(I)Z

    move-result v3

    if-nez v3, :cond_14

    goto/32 :goto_24

    :cond_14
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v3

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result v4

    iget-object v5, p0, Lc0/c;->f:[F

    aput v3, v5, v2

    iget-object v3, p0, Lc0/c;->g:[F

    aput v4, v3, v2

    :goto_24
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_5

    :cond_29
    return-void
.end method

.method private c(FFII)Z
    .registers 8

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p2

    iget-object v0, p0, Lc0/c;->h:[I

    aget v0, v0, p3

    and-int/2addr v0, p4

    const/4 v1, 0x0

    if-ne v0, p4, :cond_58

    iget v0, p0, Lc0/c;->p:I

    and-int/2addr v0, p4

    if-eqz v0, :cond_58

    iget-object v0, p0, Lc0/c;->j:[I

    aget v0, v0, p3

    and-int/2addr v0, p4

    if-eq v0, p4, :cond_58

    iget-object v0, p0, Lc0/c;->i:[I

    aget v0, v0, p3

    and-int/2addr v0, p4

    if-eq v0, p4, :cond_58

    iget v0, p0, Lc0/c;->b:I

    int-to-float v2, v0

    cmpg-float v2, p1, v2

    if-gtz v2, :cond_32

    int-to-float v0, v0

    cmpg-float v0, p2, v0

    if-gtz v0, :cond_32

    goto/32 :goto_58

    :cond_32
    const/high16 v0, 0x3f000000    # 0.5f

    mul-float/2addr p2, v0

    cmpg-float p2, p1, p2

    if-gez p2, :cond_49

    iget-object p2, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {p2, p4}, Lc0/c$c;->g(I)Z

    move-result p2

    if-eqz p2, :cond_49

    iget-object p1, p0, Lc0/c;->j:[I

    aget p2, p1, p3

    or-int/2addr p2, p4

    aput p2, p1, p3

    return v1

    :cond_49
    iget-object p2, p0, Lc0/c;->i:[I

    aget p2, p2, p3

    and-int/2addr p2, p4

    if-nez p2, :cond_58

    iget p2, p0, Lc0/c;->b:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_58

    const/4 v1, 0x1

    :cond_58
    :goto_58
    return v1
.end method

.method private d(Landroid/view/View;FF)Z
    .registers 8

    const/4 v0, 0x0

    if-nez p1, :cond_4

    return v0

    :cond_4
    iget-object v1, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v1, p1}, Lc0/c$c;->d(Landroid/view/View;)I

    move-result v1

    const/4 v2, 0x1

    if-lez v1, :cond_11

    move v1, v2

    goto/32 :goto_12

    :cond_11
    move v1, v0

    :goto_12
    iget-object v3, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v3, p1}, Lc0/c$c;->e(Landroid/view/View;)I

    move-result p1

    if-lez p1, :cond_1e

    move p1, v2

    goto/32 :goto_1f

    :cond_1e
    move p1, v0

    :goto_1f
    if-eqz v1, :cond_30

    if-eqz p1, :cond_30

    mul-float/2addr p2, p2

    mul-float/2addr p3, p3

    add-float/2addr p2, p3

    iget p1, p0, Lc0/c;->b:I

    mul-int/2addr p1, p1

    int-to-float p1, p1

    cmpl-float p1, p2, p1

    if-lez p1, :cond_2f

    move v0, v2

    :cond_2f
    return v0

    :cond_30
    if-eqz v1, :cond_3f

    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget p2, p0, Lc0/c;->b:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_3e

    move v0, v2

    :cond_3e
    return v0

    :cond_3f
    if-eqz p1, :cond_4d

    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result p1

    iget p2, p0, Lc0/c;->b:I

    int-to-float p2, p2

    cmpl-float p1, p1, p2

    if-lez p1, :cond_4d

    move v0, v2

    :cond_4d
    return v0
.end method

.method private e(FFF)F
    .registers 6

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result v0

    cmpg-float p2, v0, p2

    const/4 v1, 0x0

    if-gez p2, :cond_a

    return v1

    :cond_a
    cmpl-float p2, v0, p3

    if-lez p2, :cond_17

    cmpl-float p1, p1, v1

    if-lez p1, :cond_15

    goto/32 :goto_16

    :cond_15
    neg-float p3, p3

    :goto_16
    return p3

    :cond_17
    return p1
.end method

.method private f(III)I
    .registers 5

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result v0

    if-ge v0, p2, :cond_8

    const/4 p1, 0x0

    return p1

    :cond_8
    if-le v0, p3, :cond_11

    if-lez p1, :cond_f

    goto/32 :goto_10

    :cond_f
    neg-int p3, p3

    :goto_10
    return p3

    :cond_11
    return p1
.end method

.method private g()V
    .registers 3

    iget-object v0, p0, Lc0/c;->d:[F

    if-nez v0, :cond_5

    return-void

    :cond_5
    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, Lc0/c;->e:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, Lc0/c;->f:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, Lc0/c;->g:[F

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([FF)V

    iget-object v0, p0, Lc0/c;->h:[I

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iget-object v0, p0, Lc0/c;->i:[I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iget-object v0, p0, Lc0/c;->j:[I

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iput v1, p0, Lc0/c;->k:I

    return-void
.end method

.method private h(I)V
    .registers 4

    iget-object v0, p0, Lc0/c;->d:[F

    if-eqz v0, :cond_34

    invoke-virtual {p0, p1}, Lc0/c;->w(I)Z

    move-result v0

    if-nez v0, :cond_d

    goto/32 :goto_34

    :cond_d
    iget-object v0, p0, Lc0/c;->d:[F

    const/4 v1, 0x0

    aput v1, v0, p1

    iget-object v0, p0, Lc0/c;->e:[F

    aput v1, v0, p1

    iget-object v0, p0, Lc0/c;->f:[F

    aput v1, v0, p1

    iget-object v0, p0, Lc0/c;->g:[F

    aput v1, v0, p1

    iget-object v0, p0, Lc0/c;->h:[I

    const/4 v1, 0x0

    aput v1, v0, p1

    iget-object v0, p0, Lc0/c;->i:[I

    aput v1, v0, p1

    iget-object v0, p0, Lc0/c;->j:[I

    aput v1, v0, p1

    iget v0, p0, Lc0/c;->k:I

    const/4 v1, 0x1

    shl-int p1, v1, p1

    not-int p1, p1

    and-int/2addr p1, v0

    iput p1, p0, Lc0/c;->k:I

    :cond_34
    :goto_34
    return-void
.end method

.method private i(III)I
    .registers 7

    if-nez p1, :cond_4

    const/4 p1, 0x0

    return p1

    :cond_4
    iget-object v0, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getWidth()I

    move-result v0

    div-int/lit8 v1, v0, 0x2

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result v2

    int-to-float v2, v2

    int-to-float v0, v0

    div-float/2addr v2, v0

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Ljava/lang/Math;->min(FF)F

    move-result v2

    int-to-float v1, v1

    invoke-direct {p0, v2}, Lc0/c;->o(F)F

    move-result v2

    mul-float/2addr v2, v1

    add-float/2addr v1, v2

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result p2

    if-lez p2, :cond_38

    const/high16 p1, 0x447a0000    # 1000.0f

    int-to-float p2, p2

    div-float/2addr v1, p2

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result p2

    mul-float/2addr p2, p1

    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    move-result p1

    mul-int/lit8 p1, p1, 0x4

    goto/32 :goto_44

    :cond_38
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    int-to-float p1, p1

    int-to-float p2, p3

    div-float/2addr p1, p2

    add-float/2addr p1, v0

    const/high16 p2, 0x43800000    # 256.0f

    mul-float/2addr p1, p2

    float-to-int p1, p1

    :goto_44
    const/16 p2, 0x258

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    return p1
.end method

.method private j(Landroid/view/View;IIII)I
    .registers 12

    iget v0, p0, Lc0/c;->n:F

    float-to-int v0, v0

    iget v1, p0, Lc0/c;->m:F

    float-to-int v1, v1

    invoke-direct {p0, p4, v0, v1}, Lc0/c;->f(III)I

    move-result p4

    iget v0, p0, Lc0/c;->n:F

    float-to-int v0, v0

    iget v1, p0, Lc0/c;->m:F

    float-to-int v1, v1

    invoke-direct {p0, p5, v0, v1}, Lc0/c;->f(III)I

    move-result p5

    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    move-result v0

    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    move-result v1

    invoke-static {p4}, Ljava/lang/Math;->abs(I)I

    move-result v2

    invoke-static {p5}, Ljava/lang/Math;->abs(I)I

    move-result v3

    add-int v4, v2, v3

    add-int v5, v0, v1

    if-eqz p4, :cond_2f

    int-to-float v0, v2

    int-to-float v2, v4

    goto/32 :goto_31

    :cond_2f
    int-to-float v0, v0

    int-to-float v2, v5

    :goto_31
    div-float/2addr v0, v2

    if-eqz p5, :cond_39

    int-to-float v1, v3

    int-to-float v2, v4

    goto/32 :goto_3b

    :cond_39
    int-to-float v1, v1

    int-to-float v2, v5

    :goto_3b
    div-float/2addr v1, v2

    iget-object v2, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v2, p1}, Lc0/c$c;->d(Landroid/view/View;)I

    move-result v2

    invoke-direct {p0, p2, p4, v2}, Lc0/c;->i(III)I

    move-result p2

    iget-object p4, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {p4, p1}, Lc0/c$c;->e(Landroid/view/View;)I

    move-result p1

    invoke-direct {p0, p3, p5, p1}, Lc0/c;->i(III)I

    move-result p1

    int-to-float p2, p2

    mul-float/2addr p2, v0

    int-to-float p1, p1

    mul-float/2addr p1, v1

    add-float/2addr p2, p1

    float-to-int p1, p2

    return p1
.end method

.method public static l(Landroid/view/ViewGroup;FLc0/c$c;)Lc0/c;
    .registers 4

    invoke-static {p0, p2}, Lc0/c;->m(Landroid/view/ViewGroup;Lc0/c$c;)Lc0/c;

    move-result-object p0

    iget p2, p0, Lc0/c;->b:I

    int-to-float p2, p2

    const/high16 v0, 0x3f800000    # 1.0f

    div-float/2addr v0, p1

    mul-float/2addr p2, v0

    float-to-int p1, p2

    iput p1, p0, Lc0/c;->b:I

    return-object p0
.end method

.method public static m(Landroid/view/ViewGroup;Lc0/c$c;)Lc0/c;
    .registers 4

    new-instance v0, Lc0/c;

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, p0, p1}, Lc0/c;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;Lc0/c$c;)V

    return-object v0
.end method

.method private n(FF)V
    .registers 6

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc0/c;->t:Z

    iget-object v1, p0, Lc0/c;->r:Lc0/c$c;

    iget-object v2, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v1, v2, p1, p2}, Lc0/c$c;->l(Landroid/view/View;FF)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc0/c;->t:Z

    iget p2, p0, Lc0/c;->a:I

    if-ne p2, v0, :cond_14

    invoke-virtual {p0, p1}, Lc0/c;->E(I)V

    :cond_14
    return-void
.end method

.method private o(F)F
    .registers 4

    const/high16 v0, 0x3f000000    # 0.5f

    sub-float/2addr p1, v0

    const v0, 0x3ef1463b

    mul-float/2addr p1, v0

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    move-result-wide v0

    double-to-float p1, v0

    return p1
.end method

.method private p(IIII)V
    .registers 15

    iget-object v0, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v0

    iget-object v1, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v1

    if-eqz p3, :cond_1d

    iget-object v2, p0, Lc0/c;->r:Lc0/c$c;

    iget-object v3, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v2, v3, p1, p3}, Lc0/c$c;->a(Landroid/view/View;II)I

    move-result p1

    iget-object v2, p0, Lc0/c;->s:Landroid/view/View;

    sub-int v3, p1, v0

    invoke-static {v2, v3}, Ly/p;->M(Landroid/view/View;I)V

    :cond_1d
    move v6, p1

    if-eqz p4, :cond_2f

    iget-object p1, p0, Lc0/c;->r:Lc0/c$c;

    iget-object v2, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {p1, v2, p2, p4}, Lc0/c$c;->b(Landroid/view/View;II)I

    move-result p2

    iget-object p1, p0, Lc0/c;->s:Landroid/view/View;

    sub-int v2, p2, v1

    invoke-static {p1, v2}, Ly/p;->N(Landroid/view/View;I)V

    :cond_2f
    move v7, p2

    if-nez p3, :cond_34

    if-eqz p4, :cond_3f

    :cond_34
    sub-int v8, v6, v0

    sub-int v9, v7, v1

    iget-object v4, p0, Lc0/c;->r:Lc0/c$c;

    iget-object v5, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual/range {v4 .. v9}, Lc0/c$c;->k(Landroid/view/View;IIII)V

    :cond_3f
    return-void
.end method

.method private q(I)V
    .registers 11

    iget-object v0, p0, Lc0/c;->d:[F

    if-eqz v0, :cond_7

    array-length v1, v0

    if-gt v1, p1, :cond_50

    :cond_7
    add-int/lit8 p1, p1, 0x1

    new-array v1, p1, [F

    new-array v2, p1, [F

    new-array v3, p1, [F

    new-array v4, p1, [F

    new-array v5, p1, [I

    new-array v6, p1, [I

    new-array p1, p1, [I

    if-eqz v0, :cond_42

    array-length v7, v0

    const/4 v8, 0x0

    invoke-static {v0, v8, v1, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Lc0/c;->e:[F

    array-length v7, v0

    invoke-static {v0, v8, v2, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Lc0/c;->f:[F

    array-length v7, v0

    invoke-static {v0, v8, v3, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Lc0/c;->g:[F

    array-length v7, v0

    invoke-static {v0, v8, v4, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Lc0/c;->h:[I

    array-length v7, v0

    invoke-static {v0, v8, v5, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Lc0/c;->i:[I

    array-length v7, v0

    invoke-static {v0, v8, v6, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p0, Lc0/c;->j:[I

    array-length v7, v0

    invoke-static {v0, v8, p1, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_42
    iput-object v1, p0, Lc0/c;->d:[F

    iput-object v2, p0, Lc0/c;->e:[F

    iput-object v3, p0, Lc0/c;->f:[F

    iput-object v4, p0, Lc0/c;->g:[F

    iput-object v5, p0, Lc0/c;->h:[I

    iput-object v6, p0, Lc0/c;->i:[I

    iput-object p1, p0, Lc0/c;->j:[I

    :cond_50
    return-void
.end method

.method private s(IIII)Z
    .registers 15

    iget-object v0, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    move-result v2

    iget-object v0, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    move-result v3

    sub-int/2addr p1, v2

    sub-int/2addr p2, v3

    if-nez p1, :cond_1c

    if-nez p2, :cond_1c

    iget-object p1, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {p1}, Landroid/widget/OverScroller;->abortAnimation()V

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lc0/c;->E(I)V

    return p1

    :cond_1c
    iget-object v5, p0, Lc0/c;->s:Landroid/view/View;

    move-object v4, p0

    move v6, p1

    move v7, p2

    move v8, p3

    move v9, p4

    invoke-direct/range {v4 .. v9}, Lc0/c;->j(Landroid/view/View;IIII)I

    move-result v6

    iget-object v1, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    move v4, p1

    move v5, p2

    invoke-virtual/range {v1 .. v6}, Landroid/widget/OverScroller;->startScroll(IIIII)V

    const/4 p1, 0x2

    invoke-virtual {p0, p1}, Lc0/c;->E(I)V

    const/4 p1, 0x1

    return p1
.end method

.method private t(II)I
    .registers 6

    iget-object v0, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getLeft()I

    move-result v0

    iget v1, p0, Lc0/c;->o:I

    add-int/2addr v0, v1

    if-ge p1, v0, :cond_f

    const/4 v0, 0x1

    goto/32 :goto_10

    :cond_f
    const/4 v0, 0x0

    :goto_10
    iget-object v1, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getTop()I

    move-result v1

    iget v2, p0, Lc0/c;->o:I

    add-int/2addr v1, v2

    if-ge p2, v1, :cond_1d

    or-int/lit8 v0, v0, 0x4

    :cond_1d
    iget-object v1, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getRight()I

    move-result v1

    iget v2, p0, Lc0/c;->o:I

    sub-int/2addr v1, v2

    if-le p1, v1, :cond_2a

    or-int/lit8 v0, v0, 0x2

    :cond_2a
    iget-object p1, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getBottom()I

    move-result p1

    iget v1, p0, Lc0/c;->o:I

    sub-int/2addr p1, v1

    if-le p2, p1, :cond_37

    or-int/lit8 v0, v0, 0x8

    :cond_37
    return v0
.end method

.method private x(I)Z
    .registers 4

    invoke-virtual {p0, p1}, Lc0/c;->w(I)Z

    move-result v0

    if-nez v0, :cond_2f

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "Ignoring pointerId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " because ACTION_DOWN was not received "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "for this pointer before ACTION_MOVE. It likely happened because "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " ViewDragHelper did not receive all the events in the event stream."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string/jumbo v0, "ViewDragHelper"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    return p1

    :cond_2f
    const/4 p1, 0x1

    return p1
.end method


# virtual methods
.method E(I)V
    .registers 4

    iget-object v0, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    iget-object v1, p0, Lc0/c;->v:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget v0, p0, Lc0/c;->a:I

    if-eq v0, p1, :cond_19

    iput p1, p0, Lc0/c;->a:I

    iget-object v0, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v0, p1}, Lc0/c$c;->j(I)V

    iget p1, p0, Lc0/c;->a:I

    if-nez p1, :cond_19

    const/4 p1, 0x0

    iput-object p1, p0, Lc0/c;->s:Landroid/view/View;

    :cond_19
    return-void
.end method

.method public F(II)Z
    .registers 6

    iget-boolean v0, p0, Lc0/c;->t:Z

    if-eqz v0, :cond_1b

    iget-object v0, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    iget v1, p0, Lc0/c;->c:I

    invoke-virtual {v0, v1}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    move-result v0

    float-to-int v0, v0

    iget-object v1, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    iget v2, p0, Lc0/c;->c:I

    invoke-virtual {v1, v2}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    move-result v1

    float-to-int v1, v1

    invoke-direct {p0, p1, p2, v0, v1}, Lc0/c;->s(IIII)Z

    move-result p1

    return p1

    :cond_1b
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public G(Landroid/view/MotionEvent;)Z
    .registers 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v3

    if-nez v2, :cond_11

    invoke-virtual/range {p0 .. p0}, Lc0/c;->a()V

    :cond_11
    iget-object v4, v0, Lc0/c;->l:Landroid/view/VelocityTracker;

    if-nez v4, :cond_1b

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v4

    iput-object v4, v0, Lc0/c;->l:Landroid/view/VelocityTracker;

    :cond_1b
    iget-object v4, v0, Lc0/c;->l:Landroid/view/VelocityTracker;

    invoke-virtual {v4, v1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    const/4 v4, 0x2

    const/4 v6, 0x1

    if-eqz v2, :cond_11a

    if-eq v2, v6, :cond_114

    if-eq v2, v4, :cond_77

    const/4 v7, 0x3

    if-eq v2, v7, :cond_114

    const/4 v7, 0x5

    if-eq v2, v7, :cond_3f

    const/4 v4, 0x6

    if-eq v2, v4, :cond_35

    :cond_31
    :goto_31
    const/4 v5, 0x0

    goto/32 :goto_14b

    :cond_35
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    invoke-direct {v0, v1}, Lc0/c;->h(I)V

    goto/32 :goto_31

    :cond_3f
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getX(I)F

    move-result v7

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getY(I)F

    move-result v1

    invoke-direct {v0, v7, v1, v2}, Lc0/c;->C(FFI)V

    iget v3, v0, Lc0/c;->a:I

    if-nez v3, :cond_65

    iget-object v1, v0, Lc0/c;->h:[I

    aget v1, v1, v2

    iget v3, v0, Lc0/c;->p:I

    and-int v4, v1, v3

    if-eqz v4, :cond_31

    iget-object v4, v0, Lc0/c;->r:Lc0/c$c;

    and-int/2addr v1, v3

    invoke-virtual {v4, v1, v2}, Lc0/c$c;->h(II)V

    goto/32 :goto_31

    :cond_65
    if-ne v3, v4, :cond_31

    float-to-int v3, v7

    float-to-int v1, v1

    invoke-virtual {v0, v3, v1}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object v1

    iget-object v3, v0, Lc0/c;->s:Landroid/view/View;

    if-ne v1, v3, :cond_31

    invoke-virtual {v0, v1, v2}, Lc0/c;->I(Landroid/view/View;I)Z

    goto/32 :goto_31

    :cond_77
    iget-object v2, v0, Lc0/c;->d:[F

    if-eqz v2, :cond_31

    iget-object v2, v0, Lc0/c;->e:[F

    if-nez v2, :cond_82

    goto/32 :goto_31

    :cond_82
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v2

    const/4 v3, 0x0

    :goto_87
    if-ge v3, v2, :cond_10e

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v4

    invoke-direct {v0, v4}, Lc0/c;->x(I)Z

    move-result v7

    if-nez v7, :cond_96

    goto/32 :goto_109

    :cond_96
    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getX(I)F

    move-result v7

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getY(I)F

    move-result v8

    iget-object v9, v0, Lc0/c;->d:[F

    aget v9, v9, v4

    sub-float v9, v7, v9

    iget-object v10, v0, Lc0/c;->e:[F

    aget v10, v10, v4

    sub-float v10, v8, v10

    float-to-int v7, v7

    float-to-int v8, v8

    invoke-virtual {v0, v7, v8}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object v7

    if-eqz v7, :cond_bc

    invoke-direct {v0, v7, v9, v10}, Lc0/c;->d(Landroid/view/View;FF)Z

    move-result v8

    if-eqz v8, :cond_bc

    move v8, v6

    goto/32 :goto_bd

    :cond_bc
    const/4 v8, 0x0

    :goto_bd
    if-eqz v8, :cond_f4

    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    move-result v11

    float-to-int v12, v9

    add-int v13, v11, v12

    iget-object v14, v0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v14, v7, v13, v12}, Lc0/c$c;->a(Landroid/view/View;II)I

    move-result v12

    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    move-result v13

    float-to-int v14, v10

    add-int v15, v13, v14

    iget-object v5, v0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v5, v7, v15, v14}, Lc0/c$c;->b(Landroid/view/View;II)I

    move-result v5

    iget-object v14, v0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v14, v7}, Lc0/c$c;->d(Landroid/view/View;)I

    move-result v14

    iget-object v15, v0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v15, v7}, Lc0/c$c;->e(Landroid/view/View;)I

    move-result v15

    if-eqz v14, :cond_eb

    if-lez v14, :cond_f4

    if-ne v12, v11, :cond_f4

    :cond_eb
    if-eqz v15, :cond_10e

    if-lez v15, :cond_f4

    if-ne v5, v13, :cond_f4

    goto/32 :goto_10e

    :cond_f4
    invoke-direct {v0, v9, v10, v4}, Lc0/c;->B(FFI)V

    iget v5, v0, Lc0/c;->a:I

    if-ne v5, v6, :cond_fe

    goto/32 :goto_10e

    :cond_fe
    if-eqz v8, :cond_109

    invoke-virtual {v0, v7, v4}, Lc0/c;->I(Landroid/view/View;I)Z

    move-result v4

    if-eqz v4, :cond_109

    goto/32 :goto_10e

    :cond_109
    :goto_109
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_87

    :cond_10e
    :goto_10e
    invoke-direct/range {p0 .. p1}, Lc0/c;->D(Landroid/view/MotionEvent;)V

    goto/32 :goto_31

    :cond_114
    invoke-virtual/range {p0 .. p0}, Lc0/c;->a()V

    goto/32 :goto_31

    :cond_11a
    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v3

    const/4 v5, 0x0

    invoke-virtual {v1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    invoke-direct {v0, v2, v3, v1}, Lc0/c;->C(FFI)V

    float-to-int v2, v2

    float-to-int v3, v3

    invoke-virtual {v0, v2, v3}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object v2

    iget-object v3, v0, Lc0/c;->s:Landroid/view/View;

    if-ne v2, v3, :cond_13b

    iget v3, v0, Lc0/c;->a:I

    if-ne v3, v4, :cond_13b

    invoke-virtual {v0, v2, v1}, Lc0/c;->I(Landroid/view/View;I)Z

    :cond_13b
    iget-object v2, v0, Lc0/c;->h:[I

    aget v2, v2, v1

    iget v3, v0, Lc0/c;->p:I

    and-int v4, v2, v3

    if-eqz v4, :cond_14b

    iget-object v4, v0, Lc0/c;->r:Lc0/c$c;

    and-int/2addr v2, v3

    invoke-virtual {v4, v2, v1}, Lc0/c$c;->h(II)V

    :cond_14b
    :goto_14b
    iget v1, v0, Lc0/c;->a:I

    if-ne v1, v6, :cond_150

    move v5, v6

    :cond_150
    return v5
.end method

.method public H(Landroid/view/View;II)Z
    .registers 4

    iput-object p1, p0, Lc0/c;->s:Landroid/view/View;

    const/4 p1, -0x1

    iput p1, p0, Lc0/c;->c:I

    const/4 p1, 0x0

    invoke-direct {p0, p2, p3, p1, p1}, Lc0/c;->s(IIII)Z

    move-result p1

    if-nez p1, :cond_17

    iget p2, p0, Lc0/c;->a:I

    if-nez p2, :cond_17

    iget-object p2, p0, Lc0/c;->s:Landroid/view/View;

    if-eqz p2, :cond_17

    const/4 p2, 0x0

    iput-object p2, p0, Lc0/c;->s:Landroid/view/View;

    :cond_17
    return p1
.end method

.method I(Landroid/view/View;I)Z
    .registers 5

    iget-object v0, p0, Lc0/c;->s:Landroid/view/View;

    const/4 v1, 0x1

    if-ne p1, v0, :cond_a

    iget v0, p0, Lc0/c;->c:I

    if-ne v0, p2, :cond_a

    return v1

    :cond_a
    if-eqz p1, :cond_1a

    iget-object v0, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v0, p1, p2}, Lc0/c$c;->m(Landroid/view/View;I)Z

    move-result v0

    if-eqz v0, :cond_1a

    iput p2, p0, Lc0/c;->c:I

    invoke-virtual {p0, p1, p2}, Lc0/c;->b(Landroid/view/View;I)V

    return v1

    :cond_1a
    const/4 p1, 0x0

    return p1
.end method

.method public a()V
    .registers 2

    const/4 v0, -0x1

    iput v0, p0, Lc0/c;->c:I

    invoke-direct {p0}, Lc0/c;->g()V

    iget-object v0, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    const/4 v0, 0x0

    iput-object v0, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    :cond_10
    return-void
.end method

.method public b(Landroid/view/View;I)V
    .registers 5

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    iget-object v1, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    if-ne v0, v1, :cond_16

    iput-object p1, p0, Lc0/c;->s:Landroid/view/View;

    iput p2, p0, Lc0/c;->c:I

    iget-object v0, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v0, p1, p2}, Lc0/c$c;->i(Landroid/view/View;I)V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Lc0/c;->E(I)V

    return-void

    :cond_16
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "captureChildView: parameter must be a descendant of the ViewDragHelper\'s tracked parent view ("

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, ")"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public k(Z)Z
    .registers 13

    iget v0, p0, Lc0/c;->a:I

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-ne v0, v1, :cond_6c

    iget-object v0, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {v0}, Landroid/widget/OverScroller;->computeScrollOffset()Z

    move-result v0

    iget-object v3, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {v3}, Landroid/widget/OverScroller;->getCurrX()I

    move-result v3

    iget-object v4, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {v4}, Landroid/widget/OverScroller;->getCurrY()I

    move-result v10

    iget-object v4, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    move-result v4

    sub-int v8, v3, v4

    iget-object v4, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getTop()I

    move-result v4

    sub-int v9, v10, v4

    if-eqz v8, :cond_2f

    iget-object v4, p0, Lc0/c;->s:Landroid/view/View;

    invoke-static {v4, v8}, Ly/p;->M(Landroid/view/View;I)V

    :cond_2f
    if-eqz v9, :cond_36

    iget-object v4, p0, Lc0/c;->s:Landroid/view/View;

    invoke-static {v4, v9}, Ly/p;->N(Landroid/view/View;I)V

    :cond_36
    if-nez v8, :cond_3a

    if-eqz v9, :cond_43

    :cond_3a
    iget-object v4, p0, Lc0/c;->r:Lc0/c$c;

    iget-object v5, p0, Lc0/c;->s:Landroid/view/View;

    move v6, v3

    move v7, v10

    invoke-virtual/range {v4 .. v9}, Lc0/c$c;->k(Landroid/view/View;IIII)V

    :cond_43
    if-eqz v0, :cond_5b

    iget-object v4, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {v4}, Landroid/widget/OverScroller;->getFinalX()I

    move-result v4

    if-ne v3, v4, :cond_5b

    iget-object v3, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {v3}, Landroid/widget/OverScroller;->getFinalY()I

    move-result v3

    if-ne v10, v3, :cond_5b

    iget-object v0, p0, Lc0/c;->q:Landroid/widget/OverScroller;

    invoke-virtual {v0}, Landroid/widget/OverScroller;->abortAnimation()V

    move v0, v2

    :cond_5b
    if-nez v0, :cond_6c

    if-eqz p1, :cond_69

    iget-object p1, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    iget-object v0, p0, Lc0/c;->v:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->post(Ljava/lang/Runnable;)Z

    goto/32 :goto_6c

    :cond_69
    invoke-virtual {p0, v2}, Lc0/c;->E(I)V

    :cond_6c
    :goto_6c
    iget p1, p0, Lc0/c;->a:I

    if-ne p1, v1, :cond_71

    const/4 v2, 0x1

    :cond_71
    return v2
.end method

.method public r(II)Landroid/view/View;
    .registers 6

    iget-object v0, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_8
    if-ltz v0, :cond_34

    iget-object v1, p0, Lc0/c;->u:Landroid/view/ViewGroup;

    iget-object v2, p0, Lc0/c;->r:Lc0/c$c;

    invoke-virtual {v2, v0}, Lc0/c$c;->c(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    move-result v2

    if-lt p1, v2, :cond_2f

    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    move-result v2

    if-ge p1, v2, :cond_2f

    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    move-result v2

    if-lt p2, v2, :cond_2f

    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    move-result v2

    if-ge p2, v2, :cond_2f

    return-object v1

    :cond_2f
    add-int/lit8 v0, v0, -0x1

    goto/32 :goto_8

    :cond_34
    const/4 p1, 0x0

    return-object p1
.end method

.method public u()I
    .registers 2

    iget v0, p0, Lc0/c;->b:I

    return v0
.end method

.method public v(II)Z
    .registers 4

    iget-object v0, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {p0, v0, p1, p2}, Lc0/c;->y(Landroid/view/View;II)Z

    move-result p1

    return p1
.end method

.method public w(I)Z
    .registers 4

    iget v0, p0, Lc0/c;->k:I

    const/4 v1, 0x1

    shl-int p1, v1, p1

    and-int/2addr p1, v0

    if-eqz p1, :cond_b

    goto/32 :goto_c

    :cond_b
    const/4 v1, 0x0

    :goto_c
    return v1
.end method

.method public y(Landroid/view/View;II)Z
    .registers 6

    const/4 v0, 0x0

    if-nez p1, :cond_4

    return v0

    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    move-result v1

    if-lt p2, v1, :cond_1d

    invoke-virtual {p1}, Landroid/view/View;->getRight()I

    move-result v1

    if-ge p2, v1, :cond_1d

    invoke-virtual {p1}, Landroid/view/View;->getTop()I

    move-result p2

    if-lt p3, p2, :cond_1d

    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    move-result p1

    if-ge p3, p1, :cond_1d

    const/4 v0, 0x1

    :cond_1d
    return v0
.end method

.method public z(Landroid/view/MotionEvent;)V
    .registers 11

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v1

    if-nez v0, :cond_d

    invoke-virtual {p0}, Lc0/c;->a()V

    :cond_d
    iget-object v2, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    if-nez v2, :cond_17

    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    move-result-object v2

    iput-object v2, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    :cond_17
    iget-object v2, p0, Lc0/c;->l:Landroid/view/VelocityTracker;

    invoke-virtual {v2, p1}, Landroid/view/VelocityTracker;->addMovement(Landroid/view/MotionEvent;)V

    const/4 v2, 0x0

    if-eqz v0, :cond_161

    const/4 v3, 0x1

    if-eq v0, v3, :cond_154

    const/4 v4, 0x2

    if-eq v0, v4, :cond_c7

    const/4 v4, 0x3

    if-eq v0, v4, :cond_bc

    const/4 v4, 0x5

    if-eq v0, v4, :cond_7d

    const/4 v4, 0x6

    if-eq v0, v4, :cond_31

    goto/32 :goto_189

    :cond_31
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v0

    iget v1, p0, Lc0/c;->a:I

    if-ne v1, v3, :cond_77

    iget v1, p0, Lc0/c;->c:I

    if-ne v0, v1, :cond_77

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v1

    :goto_41
    const/4 v3, -0x1

    if-ge v2, v1, :cond_71

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v4

    iget v5, p0, Lc0/c;->c:I

    if-ne v4, v5, :cond_4f

    goto/32 :goto_6c

    :cond_4f
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    float-to-int v5, v5

    float-to-int v6, v6

    invoke-virtual {p0, v5, v6}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object v5

    iget-object v6, p0, Lc0/c;->s:Landroid/view/View;

    if-ne v5, v6, :cond_6c

    invoke-virtual {p0, v6, v4}, Lc0/c;->I(Landroid/view/View;I)Z

    move-result v4

    if-eqz v4, :cond_6c

    iget p1, p0, Lc0/c;->c:I

    goto/32 :goto_72

    :cond_6c
    :goto_6c
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_41

    :cond_71
    move p1, v3

    :goto_72
    if-ne p1, v3, :cond_77

    invoke-direct {p0}, Lc0/c;->A()V

    :cond_77
    invoke-direct {p0, v0}, Lc0/c;->h(I)V

    goto/32 :goto_189

    :cond_7d
    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v0

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getX(I)F

    move-result v2

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getY(I)F

    move-result p1

    invoke-direct {p0, v2, p1, v0}, Lc0/c;->C(FFI)V

    iget v1, p0, Lc0/c;->a:I

    if-nez v1, :cond_ac

    float-to-int v1, v2

    float-to-int p1, p1

    invoke-virtual {p0, v1, p1}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, Lc0/c;->I(Landroid/view/View;I)Z

    iget-object p1, p0, Lc0/c;->h:[I

    aget p1, p1, v0

    iget v1, p0, Lc0/c;->p:I

    and-int v2, p1, v1

    if-eqz v2, :cond_189

    iget-object v2, p0, Lc0/c;->r:Lc0/c$c;

    and-int/2addr p1, v1

    invoke-virtual {v2, p1, v0}, Lc0/c$c;->h(II)V

    goto/32 :goto_189

    :cond_ac
    float-to-int v1, v2

    float-to-int p1, p1

    invoke-virtual {p0, v1, p1}, Lc0/c;->v(II)Z

    move-result p1

    if-eqz p1, :cond_189

    iget-object p1, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {p0, p1, v0}, Lc0/c;->I(Landroid/view/View;I)Z

    goto/32 :goto_189

    :cond_bc
    iget p1, p0, Lc0/c;->a:I

    if-ne p1, v3, :cond_15b

    const/4 p1, 0x0

    invoke-direct {p0, p1, p1}, Lc0/c;->n(FF)V

    goto/32 :goto_15b

    :cond_c7
    iget v0, p0, Lc0/c;->a:I

    if-ne v0, v3, :cond_109

    iget v0, p0, Lc0/c;->c:I

    invoke-direct {p0, v0}, Lc0/c;->x(I)Z

    move-result v0

    if-nez v0, :cond_d6

    goto/32 :goto_189

    :cond_d6
    iget v0, p0, Lc0/c;->c:I

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getX(I)F

    move-result v1

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getY(I)F

    move-result v0

    iget-object v2, p0, Lc0/c;->f:[F

    iget v3, p0, Lc0/c;->c:I

    aget v2, v2, v3

    sub-float/2addr v1, v2

    float-to-int v1, v1

    iget-object v2, p0, Lc0/c;->g:[F

    aget v2, v2, v3

    sub-float/2addr v0, v2

    float-to-int v0, v0

    iget-object v2, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    move-result v2

    add-int/2addr v2, v1

    iget-object v3, p0, Lc0/c;->s:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    move-result v3

    add-int/2addr v3, v0

    invoke-direct {p0, v2, v3, v1, v0}, Lc0/c;->p(IIII)V

    :cond_103
    :goto_103
    invoke-direct {p0, p1}, Lc0/c;->D(Landroid/view/MotionEvent;)V

    goto/32 :goto_189

    :cond_109
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    :goto_10d
    if-ge v2, v0, :cond_103

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v1

    invoke-direct {p0, v1}, Lc0/c;->x(I)Z

    move-result v4

    if-nez v4, :cond_11c

    goto/32 :goto_14f

    :cond_11c
    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getX(I)F

    move-result v4

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    iget-object v6, p0, Lc0/c;->d:[F

    aget v6, v6, v1

    sub-float v6, v4, v6

    iget-object v7, p0, Lc0/c;->e:[F

    aget v7, v7, v1

    sub-float v7, v5, v7

    invoke-direct {p0, v6, v7, v1}, Lc0/c;->B(FFI)V

    iget v8, p0, Lc0/c;->a:I

    if-ne v8, v3, :cond_13a

    goto/32 :goto_103

    :cond_13a
    float-to-int v4, v4

    float-to-int v5, v5

    invoke-virtual {p0, v4, v5}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object v4

    invoke-direct {p0, v4, v6, v7}, Lc0/c;->d(Landroid/view/View;FF)Z

    move-result v5

    if-eqz v5, :cond_14f

    invoke-virtual {p0, v4, v1}, Lc0/c;->I(Landroid/view/View;I)Z

    move-result v1

    if-eqz v1, :cond_14f

    goto/32 :goto_103

    :cond_14f
    :goto_14f
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_10d

    :cond_154
    iget p1, p0, Lc0/c;->a:I

    if-ne p1, v3, :cond_15b

    invoke-direct {p0}, Lc0/c;->A()V

    :cond_15b
    :goto_15b
    invoke-virtual {p0}, Lc0/c;->a()V

    goto/32 :goto_189

    :cond_161
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p1

    float-to-int v2, v0

    float-to-int v3, v1

    invoke-virtual {p0, v2, v3}, Lc0/c;->r(II)Landroid/view/View;

    move-result-object v2

    invoke-direct {p0, v0, v1, p1}, Lc0/c;->C(FFI)V

    invoke-virtual {p0, v2, p1}, Lc0/c;->I(Landroid/view/View;I)Z

    iget-object v0, p0, Lc0/c;->h:[I

    aget v0, v0, p1

    iget v1, p0, Lc0/c;->p:I

    and-int v2, v0, v1

    if-eqz v2, :cond_189

    iget-object v2, p0, Lc0/c;->r:Lc0/c$c;

    and-int/2addr v0, v1

    invoke-virtual {v2, v0, p1}, Lc0/c$c;->h(II)V

    :cond_189
    :goto_189
    return-void
.end method
