.class public abstract Lc0/a;
.super Ly/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc0/a$c;
    }
.end annotation


# static fields
.field private static final n:Landroid/graphics/Rect;

.field private static final o:Lc0/b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc0/b$a<",
            "Lz/c;",
            ">;"
        }
    .end annotation
.end field

.field private static final p:Lc0/b$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc0/b$b<",
            "Lk/h<",
            "Lz/c;",
            ">;",
            "Lz/c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final d:Landroid/graphics/Rect;

.field private final e:Landroid/graphics/Rect;

.field private final f:Landroid/graphics/Rect;

.field private final g:[I

.field private final h:Landroid/view/accessibility/AccessibilityManager;

.field private final i:Landroid/view/View;

.field private j:Lc0/a$c;

.field k:I

.field l:I

.field private m:I


# direct methods
.method static constructor <clinit>()V
    .registers 3

    new-instance v0, Landroid/graphics/Rect;

    const v1, 0x7fffffff

    const/high16 v2, -0x80000000

    invoke-direct {v0, v1, v1, v2, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    sput-object v0, Lc0/a;->n:Landroid/graphics/Rect;

    new-instance v0, Lc0/a$a;

    invoke-direct {v0}, Lc0/a$a;-><init>()V

    sput-object v0, Lc0/a;->o:Lc0/b$a;

    new-instance v0, Lc0/a$b;

    invoke-direct {v0}, Lc0/a$b;-><init>()V

    sput-object v0, Lc0/a;->p:Lc0/b$b;

    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .registers 4

    invoke-direct {p0}, Ly/a;-><init>()V

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lc0/a;->d:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lc0/a;->e:Landroid/graphics/Rect;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lc0/a;->f:Landroid/graphics/Rect;

    const/4 v0, 0x2

    new-array v0, v0, [I

    iput-object v0, p0, Lc0/a;->g:[I

    const/high16 v0, -0x80000000

    iput v0, p0, Lc0/a;->k:I

    iput v0, p0, Lc0/a;->l:I

    iput v0, p0, Lc0/a;->m:I

    if-eqz p1, :cond_46

    iput-object p1, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string/jumbo v1, "accessibility"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    iput-object v0, p0, Lc0/a;->h:Landroid/view/accessibility/AccessibilityManager;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/view/View;->setFocusable(Z)V

    invoke-static {p1}, Ly/p;->r(Landroid/view/View;)I

    move-result v1

    if-nez v1, :cond_45

    invoke-static {p1, v0}, Ly/p;->j0(Landroid/view/View;I)V

    :cond_45
    return-void

    :cond_46
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "View may not be null"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private static D(Landroid/view/View;ILandroid/graphics/Rect;)Landroid/graphics/Rect;
    .registers 7

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    const/16 v1, 0x11

    const/4 v2, 0x0

    if-eq p1, v1, :cond_34

    const/16 v1, 0x21

    if-eq p1, v1, :cond_2e

    const/16 v1, 0x42

    const/4 v3, -0x1

    if-eq p1, v1, :cond_28

    const/16 p0, 0x82

    if-ne p1, p0, :cond_20

    invoke-virtual {p2, v2, v3, v0, v3}, Landroid/graphics/Rect;->set(IIII)V

    goto/32 :goto_37

    :cond_20
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_28
    invoke-virtual {p2, v3, v2, v3, p0}, Landroid/graphics/Rect;->set(IIII)V

    goto/32 :goto_37

    :cond_2e
    invoke-virtual {p2, v2, p0, v0, p0}, Landroid/graphics/Rect;->set(IIII)V

    goto/32 :goto_37

    :cond_34
    invoke-virtual {p2, v0, v2, v0, p0}, Landroid/graphics/Rect;->set(IIII)V

    :goto_37
    return-object p2
.end method

.method private E(Landroid/graphics/Rect;)Z
    .registers 5

    const/4 v0, 0x0

    if-eqz p1, :cond_34

    invoke-virtual {p1}, Landroid/graphics/Rect;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_c

    goto/32 :goto_34

    :cond_c
    iget-object p1, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getWindowVisibility()I

    move-result p1

    if-eqz p1, :cond_15

    return v0

    :cond_15
    iget-object p1, p0, Lc0/a;->i:Landroid/view/View;

    :cond_17
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of v1, p1, Landroid/view/View;

    if-eqz v1, :cond_31

    check-cast p1, Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    move-result v1

    const/4 v2, 0x0

    cmpg-float v1, v1, v2

    if-lez v1, :cond_30

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v1

    if-eqz v1, :cond_17

    :cond_30
    return v0

    :cond_31
    if-eqz p1, :cond_34

    const/4 v0, 0x1

    :cond_34
    :goto_34
    return v0
.end method

.method private static F(I)I
    .registers 2

    const/16 v0, 0x13

    if-eq p0, v0, :cond_15

    const/16 v0, 0x15

    if-eq p0, v0, :cond_12

    const/16 v0, 0x16

    if-eq p0, v0, :cond_f

    const/16 p0, 0x82

    return p0

    :cond_f
    const/16 p0, 0x42

    return p0

    :cond_12
    const/16 p0, 0x11

    return p0

    :cond_15
    const/16 p0, 0x21

    return p0
.end method

.method private G(ILandroid/graphics/Rect;)Z
    .registers 12

    invoke-direct {p0}, Lc0/a;->y()Lk/h;

    move-result-object v7

    iget v0, p0, Lc0/a;->l:I

    const/high16 v8, -0x80000000

    if-ne v0, v8, :cond_e

    const/4 v0, 0x0

    goto/32 :goto_14

    :cond_e
    invoke-virtual {v7, v0}, Lk/h;->e(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz/c;

    :goto_14
    move-object v3, v0

    const/4 v0, 0x1

    if-eq p1, v0, :cond_5f

    const/4 v1, 0x2

    if-eq p1, v1, :cond_5f

    const/16 v0, 0x11

    if-eq p1, v0, :cond_36

    const/16 v0, 0x21

    if-eq p1, v0, :cond_36

    const/16 v0, 0x42

    if-eq p1, v0, :cond_36

    const/16 v0, 0x82

    if-ne p1, v0, :cond_2e

    goto/32 :goto_36

    :cond_2e
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_36
    :goto_36
    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    iget v0, p0, Lc0/a;->l:I

    if-eq v0, v8, :cond_45

    invoke-direct {p0, v0, v4}, Lc0/a;->z(ILandroid/graphics/Rect;)V

    goto/32 :goto_52

    :cond_45
    if-eqz p2, :cond_4d

    invoke-virtual {v4, p2}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    goto/32 :goto_52

    :cond_4d
    iget-object p2, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {p2, p1, v4}, Lc0/a;->D(Landroid/view/View;ILandroid/graphics/Rect;)Landroid/graphics/Rect;

    :goto_52
    sget-object v1, Lc0/a;->p:Lc0/b$b;

    sget-object v2, Lc0/a;->o:Lc0/b$a;

    move-object v0, v7

    move v5, p1

    invoke-static/range {v0 .. v5}, Lc0/b;->c(Ljava/lang/Object;Lc0/b$b;Lc0/b$a;Ljava/lang/Object;Landroid/graphics/Rect;I)Ljava/lang/Object;

    move-result-object p1

    goto/32 :goto_78

    :cond_5f
    iget-object p2, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {p2}, Ly/p;->t(Landroid/view/View;)I

    move-result p2

    if-ne p2, v0, :cond_6b

    move v5, v0

    goto/32 :goto_6d

    :cond_6b
    const/4 p2, 0x0

    move v5, p2

    :goto_6d
    sget-object v1, Lc0/a;->p:Lc0/b$b;

    sget-object v2, Lc0/a;->o:Lc0/b$a;

    const/4 v6, 0x0

    move-object v0, v7

    move v4, p1

    invoke-static/range {v0 .. v6}, Lc0/b;->d(Ljava/lang/Object;Lc0/b$b;Lc0/b$a;Ljava/lang/Object;IZZ)Ljava/lang/Object;

    move-result-object p1

    :goto_78
    check-cast p1, Lz/c;

    if-nez p1, :cond_7f

    goto/32 :goto_87

    :cond_7f
    invoke-virtual {v7, p1}, Lk/h;->h(Ljava/lang/Object;)I

    move-result p1

    invoke-virtual {v7, p1}, Lk/h;->j(I)I

    move-result v8

    :goto_87
    invoke-virtual {p0, v8}, Lc0/a;->T(I)Z

    move-result p1

    return p1
.end method

.method private Q(IILandroid/os/Bundle;)Z
    .registers 5

    const/4 v0, 0x1

    if-eq p2, v0, :cond_22

    const/4 v0, 0x2

    if-eq p2, v0, :cond_1d

    const/16 v0, 0x40

    if-eq p2, v0, :cond_18

    const/16 v0, 0x80

    if-eq p2, v0, :cond_13

    invoke-virtual {p0, p1, p2, p3}, Lc0/a;->J(IILandroid/os/Bundle;)Z

    move-result p1

    return p1

    :cond_13
    invoke-direct {p0, p1}, Lc0/a;->n(I)Z

    move-result p1

    return p1

    :cond_18
    invoke-direct {p0, p1}, Lc0/a;->S(I)Z

    move-result p1

    return p1

    :cond_1d
    invoke-virtual {p0, p1}, Lc0/a;->o(I)Z

    move-result p1

    return p1

    :cond_22
    invoke-virtual {p0, p1}, Lc0/a;->T(I)Z

    move-result p1

    return p1
.end method

.method private R(ILandroid/os/Bundle;)Z
    .registers 4

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {v0, p1, p2}, Ly/p;->R(Landroid/view/View;ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method

.method private S(I)Z
    .registers 4

    iget-object v0, p0, Lc0/a;->h:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2e

    iget-object v0, p0, Lc0/a;->h:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v0

    if-nez v0, :cond_14

    goto/32 :goto_2e

    :cond_14
    iget v0, p0, Lc0/a;->k:I

    if-eq v0, p1, :cond_2e

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_1f

    invoke-direct {p0, v0}, Lc0/a;->n(I)Z

    :cond_1f
    iput p1, p0, Lc0/a;->k:I

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    const v0, 0x8000

    invoke-virtual {p0, p1, v0}, Lc0/a;->U(II)Z

    const/4 p1, 0x1

    return p1

    :cond_2e
    :goto_2e
    return v1
.end method

.method private V(I)V
    .registers 4

    iget v0, p0, Lc0/a;->m:I

    if-ne v0, p1, :cond_5

    return-void

    :cond_5
    iput p1, p0, Lc0/a;->m:I

    const/16 v1, 0x80

    invoke-virtual {p0, p1, v1}, Lc0/a;->U(II)Z

    const/16 p1, 0x100

    invoke-virtual {p0, v0, p1}, Lc0/a;->U(II)Z

    return-void
.end method

.method private n(I)Z
    .registers 3

    iget v0, p0, Lc0/a;->k:I

    if-ne v0, p1, :cond_14

    const/high16 v0, -0x80000000

    iput v0, p0, Lc0/a;->k:I

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    const/high16 v0, 0x10000

    invoke-virtual {p0, p1, v0}, Lc0/a;->U(II)Z

    const/4 p1, 0x1

    return p1

    :cond_14
    const/4 p1, 0x0

    return p1
.end method

.method private p()Z
    .registers 4

    iget v0, p0, Lc0/a;->l:I

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_13

    const/16 v1, 0x10

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2}, Lc0/a;->J(IILandroid/os/Bundle;)Z

    move-result v0

    if-eqz v0, :cond_13

    const/4 v0, 0x1

    goto/32 :goto_14

    :cond_13
    const/4 v0, 0x0

    :goto_14
    return v0
.end method

.method private q(II)Landroid/view/accessibility/AccessibilityEvent;
    .registers 4

    const/4 v0, -0x1

    if-eq p1, v0, :cond_8

    invoke-direct {p0, p1, p2}, Lc0/a;->r(II)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object p1

    return-object p1

    :cond_8
    invoke-direct {p0, p2}, Lc0/a;->s(I)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object p1

    return-object p1
.end method

.method private r(II)Landroid/view/accessibility/AccessibilityEvent;
    .registers 6

    invoke-static {p2}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object p2

    invoke-virtual {p0, p1}, Lc0/a;->H(I)Lz/c;

    move-result-object v0

    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getText()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0}, Lz/c;->v()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Lz/c;->q()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setContentDescription(Ljava/lang/CharSequence;)V

    invoke-virtual {v0}, Lz/c;->H()Z

    move-result v1

    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setScrollable(Z)V

    invoke-virtual {v0}, Lz/c;->G()Z

    move-result v1

    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setPassword(Z)V

    invoke-virtual {v0}, Lz/c;->C()Z

    move-result v1

    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setEnabled(Z)V

    invoke-virtual {v0}, Lz/c;->A()Z

    move-result v1

    invoke-virtual {p2, v1}, Landroid/view/accessibility/AccessibilityEvent;->setChecked(Z)V

    invoke-virtual {p0, p1, p2}, Lc0/a;->L(ILandroid/view/accessibility/AccessibilityEvent;)V

    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getText()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_54

    invoke-virtual {p2}, Landroid/view/accessibility/AccessibilityEvent;->getContentDescription()Ljava/lang/CharSequence;

    move-result-object v1

    if-eqz v1, :cond_4c

    goto/32 :goto_54

    :cond_4c
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Callbacks must add text or a content description in populateEventForVirtualViewId()"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_54
    :goto_54
    invoke-virtual {v0}, Lz/c;->o()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {p2, v0}, Landroid/view/accessibility/AccessibilityEvent;->setClassName(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {p2, v0, p1}, Lz/e;->c(Landroid/view/accessibility/AccessibilityRecord;Landroid/view/View;I)V

    iget-object p1, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroid/view/accessibility/AccessibilityEvent;->setPackageName(Ljava/lang/CharSequence;)V

    return-object p2
.end method

.method private s(I)Landroid/view/accessibility/AccessibilityEvent;
    .registers 3

    invoke-static {p1}, Landroid/view/accessibility/AccessibilityEvent;->obtain(I)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object p1

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    return-object p1
.end method

.method private t(I)Lz/c;
    .registers 9

    invoke-static {}, Lz/c;->K()Lz/c;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lz/c;->b0(Z)V

    invoke-virtual {v0, v1}, Lz/c;->d0(Z)V

    const-string/jumbo v2, "android.view.View"

    invoke-virtual {v0, v2}, Lz/c;->W(Ljava/lang/CharSequence;)V

    sget-object v2, Lc0/a;->n:Landroid/graphics/Rect;

    invoke-virtual {v0, v2}, Lz/c;->S(Landroid/graphics/Rect;)V

    invoke-virtual {v0, v2}, Lz/c;->T(Landroid/graphics/Rect;)V

    iget-object v3, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0, v3}, Lz/c;->k0(Landroid/view/View;)V

    invoke-virtual {p0, p1, v0}, Lc0/a;->N(ILz/c;)V

    invoke-virtual {v0}, Lz/c;->v()Ljava/lang/CharSequence;

    move-result-object v3

    if-nez v3, :cond_39

    invoke-virtual {v0}, Lz/c;->q()Ljava/lang/CharSequence;

    move-result-object v3

    if-eqz v3, :cond_30

    goto/32 :goto_39

    :cond_30
    new-instance p1, Ljava/lang/RuntimeException;

    const-string/jumbo v0, "Callbacks must add text or a content description in populateNodeForVirtualViewId()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_39
    :goto_39
    iget-object v3, p0, Lc0/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v0, v3}, Lz/c;->l(Landroid/graphics/Rect;)V

    iget-object v3, p0, Lc0/a;->e:Landroid/graphics/Rect;

    invoke-virtual {v3, v2}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_151

    invoke-virtual {v0}, Lz/c;->j()I

    move-result v3

    and-int/lit8 v4, v3, 0x40

    if-nez v4, :cond_148

    const/16 v4, 0x80

    and-int/2addr v3, v4

    if-nez v3, :cond_13f

    iget-object v3, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Lz/c;->i0(Ljava/lang/CharSequence;)V

    iget-object v3, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0, v3, p1}, Lz/c;->p0(Landroid/view/View;I)V

    iget v3, p0, Lc0/a;->k:I

    const/4 v5, 0x0

    if-ne v3, p1, :cond_73

    invoke-virtual {v0, v1}, Lz/c;->Q(Z)V

    invoke-virtual {v0, v4}, Lz/c;->a(I)V

    goto/32 :goto_7b

    :cond_73
    invoke-virtual {v0, v5}, Lz/c;->Q(Z)V

    const/16 v3, 0x40

    invoke-virtual {v0, v3}, Lz/c;->a(I)V

    :goto_7b
    iget v3, p0, Lc0/a;->l:I

    if-ne v3, p1, :cond_83

    move p1, v1

    goto/32 :goto_84

    :cond_83
    move p1, v5

    :goto_84
    if-eqz p1, :cond_8d

    const/4 v3, 0x2

    invoke-virtual {v0, v3}, Lz/c;->a(I)V

    goto/32 :goto_96

    :cond_8d
    invoke-virtual {v0}, Lz/c;->D()Z

    move-result v3

    if-eqz v3, :cond_96

    invoke-virtual {v0, v1}, Lz/c;->a(I)V

    :cond_96
    :goto_96
    invoke-virtual {v0, p1}, Lz/c;->e0(Z)V

    iget-object p1, p0, Lc0/a;->i:Landroid/view/View;

    iget-object v3, p0, Lc0/a;->g:[I

    invoke-virtual {p1, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    invoke-virtual {v0, p1}, Lz/c;->m(Landroid/graphics/Rect;)V

    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    invoke-virtual {p1, v2}, Landroid/graphics/Rect;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_ff

    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    invoke-virtual {v0, p1}, Lz/c;->l(Landroid/graphics/Rect;)V

    iget p1, v0, Lz/c;->b:I

    const/4 v2, -0x1

    if-eq p1, v2, :cond_e4

    invoke-static {}, Lz/c;->K()Lz/c;

    move-result-object p1

    iget v3, v0, Lz/c;->b:I

    :goto_bd
    if-eq v3, v2, :cond_e1

    iget-object v4, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {p1, v4, v2}, Lz/c;->l0(Landroid/view/View;I)V

    sget-object v4, Lc0/a;->n:Landroid/graphics/Rect;

    invoke-virtual {p1, v4}, Lz/c;->S(Landroid/graphics/Rect;)V

    invoke-virtual {p0, v3, p1}, Lc0/a;->N(ILz/c;)V

    iget-object v3, p0, Lc0/a;->e:Landroid/graphics/Rect;

    invoke-virtual {p1, v3}, Lz/c;->l(Landroid/graphics/Rect;)V

    iget-object v3, p0, Lc0/a;->d:Landroid/graphics/Rect;

    iget-object v4, p0, Lc0/a;->e:Landroid/graphics/Rect;

    iget v6, v4, Landroid/graphics/Rect;->left:I

    iget v4, v4, Landroid/graphics/Rect;->top:I

    invoke-virtual {v3, v6, v4}, Landroid/graphics/Rect;->offset(II)V

    iget v3, p1, Lz/c;->b:I

    goto/32 :goto_bd

    :cond_e1
    invoke-virtual {p1}, Lz/c;->O()V

    :cond_e4
    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    iget-object v2, p0, Lc0/a;->g:[I

    aget v2, v2, v5

    iget-object v3, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getScrollX()I

    move-result v3

    sub-int/2addr v2, v3

    iget-object v3, p0, Lc0/a;->g:[I

    aget v3, v3, v1

    iget-object v4, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getScrollY()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Rect;->offset(II)V

    :cond_ff
    iget-object p1, p0, Lc0/a;->i:Landroid/view/View;

    iget-object v2, p0, Lc0/a;->f:Landroid/graphics/Rect;

    invoke-virtual {p1, v2}, Landroid/view/View;->getLocalVisibleRect(Landroid/graphics/Rect;)Z

    move-result p1

    if-eqz p1, :cond_13e

    iget-object p1, p0, Lc0/a;->f:Landroid/graphics/Rect;

    iget-object v2, p0, Lc0/a;->g:[I

    aget v2, v2, v5

    iget-object v3, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getScrollX()I

    move-result v3

    sub-int/2addr v2, v3

    iget-object v3, p0, Lc0/a;->g:[I

    aget v3, v3, v1

    iget-object v4, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getScrollY()I

    move-result v4

    sub-int/2addr v3, v4

    invoke-virtual {p1, v2, v3}, Landroid/graphics/Rect;->offset(II)V

    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    iget-object v2, p0, Lc0/a;->f:Landroid/graphics/Rect;

    invoke-virtual {p1, v2}, Landroid/graphics/Rect;->intersect(Landroid/graphics/Rect;)Z

    move-result p1

    if-eqz p1, :cond_13e

    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    invoke-virtual {v0, p1}, Lz/c;->T(Landroid/graphics/Rect;)V

    iget-object p1, p0, Lc0/a;->d:Landroid/graphics/Rect;

    invoke-direct {p0, p1}, Lc0/a;->E(Landroid/graphics/Rect;)Z

    move-result p1

    if-eqz p1, :cond_13e

    invoke-virtual {v0, v1}, Lz/c;->r0(Z)V

    :cond_13e
    return-object v0

    :cond_13f
    new-instance p1, Ljava/lang/RuntimeException;

    const-string/jumbo v0, "Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_148
    new-instance p1, Ljava/lang/RuntimeException;

    const-string/jumbo v0, "Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_151
    new-instance p1, Ljava/lang/RuntimeException;

    const-string/jumbo v0, "Callbacks must set parent bounds in populateNodeForVirtualViewId()"

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private u()Lz/c;
    .registers 7

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {v0}, Lz/c;->L(Landroid/view/View;)Lz/c;

    move-result-object v0

    iget-object v1, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {v1, v0}, Ly/p;->P(Landroid/view/View;Lz/c;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, v1}, Lc0/a;->C(Ljava/util/List;)V

    invoke-virtual {v0}, Lz/c;->n()I

    move-result v2

    if-lez v2, :cond_2b

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-gtz v2, :cond_22

    goto/32 :goto_2b

    :cond_22
    new-instance v0, Ljava/lang/RuntimeException;

    const-string/jumbo v1, "Views cannot have both real and virtual children"

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2b
    :goto_2b
    const/4 v2, 0x0

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    :goto_30
    if-ge v2, v3, :cond_46

    iget-object v4, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {v0, v4, v5}, Lz/c;->c(Landroid/view/View;I)V

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_30

    :cond_46
    return-object v0
.end method

.method private y()Lk/h;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk/h<",
            "Lz/c;",
            ">;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, v0}, Lc0/a;->C(Ljava/util/List;)V

    new-instance v1, Lk/h;

    invoke-direct {v1}, Lk/h;-><init>()V

    const/4 v2, 0x0

    :goto_e
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_20

    invoke-direct {p0, v2}, Lc0/a;->t(I)Lz/c;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lk/h;->k(ILjava/lang/Object;)V

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_e

    :cond_20
    return-object v1
.end method

.method private z(ILandroid/graphics/Rect;)V
    .registers 3

    invoke-virtual {p0, p1}, Lc0/a;->H(I)Lz/c;

    move-result-object p1

    invoke-virtual {p1, p2}, Lz/c;->l(Landroid/graphics/Rect;)V

    return-void
.end method


# virtual methods
.method public final A()I
    .registers 2

    iget v0, p0, Lc0/a;->l:I

    return v0
.end method

.method protected abstract B(FF)I
.end method

.method protected abstract C(Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method

.method H(I)Lz/c;
    .registers 3

    const/4 v0, -0x1

    if-ne p1, v0, :cond_8

    invoke-direct {p0}, Lc0/a;->u()Lz/c;

    move-result-object p1

    return-object p1

    :cond_8
    invoke-direct {p0, p1}, Lc0/a;->t(I)Lz/c;

    move-result-object p1

    return-object p1
.end method

.method public final I(ZILandroid/graphics/Rect;)V
    .registers 6

    iget v0, p0, Lc0/a;->l:I

    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_9

    invoke-virtual {p0, v0}, Lc0/a;->o(I)Z

    :cond_9
    if-eqz p1, :cond_e

    invoke-direct {p0, p2, p3}, Lc0/a;->G(ILandroid/graphics/Rect;)Z

    :cond_e
    return-void
.end method

.method protected abstract J(IILandroid/os/Bundle;)Z
.end method

.method protected K(Landroid/view/accessibility/AccessibilityEvent;)V
    .registers 2

    return-void
.end method

.method protected L(ILandroid/view/accessibility/AccessibilityEvent;)V
    .registers 3

    return-void
.end method

.method protected M(Lz/c;)V
    .registers 2

    return-void
.end method

.method protected abstract N(ILz/c;)V
.end method

.method protected O(IZ)V
    .registers 3

    return-void
.end method

.method P(IILandroid/os/Bundle;)Z
    .registers 5

    const/4 v0, -0x1

    if-eq p1, v0, :cond_8

    invoke-direct {p0, p1, p2, p3}, Lc0/a;->Q(IILandroid/os/Bundle;)Z

    move-result p1

    return p1

    :cond_8
    invoke-direct {p0, p2, p3}, Lc0/a;->R(ILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method

.method public final T(I)Z
    .registers 4

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_12

    iget-object v0, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    move-result v0

    if-nez v0, :cond_12

    return v1

    :cond_12
    iget v0, p0, Lc0/a;->l:I

    if-ne v0, p1, :cond_17

    return v1

    :cond_17
    const/high16 v1, -0x80000000

    if-eq v0, v1, :cond_1e

    invoke-virtual {p0, v0}, Lc0/a;->o(I)Z

    :cond_1e
    iput p1, p0, Lc0/a;->l:I

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lc0/a;->O(IZ)V

    const/16 v1, 0x8

    invoke-virtual {p0, p1, v1}, Lc0/a;->U(II)Z

    return v0
.end method

.method public final U(II)Z
    .registers 5

    const/4 v0, 0x0

    const/high16 v1, -0x80000000

    if-eq p1, v1, :cond_24

    iget-object v1, p0, Lc0/a;->h:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v1}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v1

    if-nez v1, :cond_10

    goto/32 :goto_24

    :cond_10
    iget-object v1, p0, Lc0/a;->i:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    if-nez v1, :cond_19

    return v0

    :cond_19
    invoke-direct {p0, p1, p2}, Lc0/a;->q(II)Landroid/view/accessibility/AccessibilityEvent;

    move-result-object p1

    iget-object p2, p0, Lc0/a;->i:Landroid/view/View;

    invoke-static {v1, p2, p1}, Ly/s;->h(Landroid/view/ViewParent;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z

    move-result p1

    return p1

    :cond_24
    :goto_24
    return v0
.end method

.method public b(Landroid/view/View;)Lz/d;
    .registers 2

    iget-object p1, p0, Lc0/a;->j:Lc0/a$c;

    if-nez p1, :cond_b

    new-instance p1, Lc0/a$c;

    invoke-direct {p1, p0}, Lc0/a$c;-><init>(Lc0/a;)V

    iput-object p1, p0, Lc0/a;->j:Lc0/a$c;

    :cond_b
    iget-object p1, p0, Lc0/a;->j:Lc0/a$c;

    return-object p1
.end method

.method public f(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V
    .registers 3

    invoke-super {p0, p1, p2}, Ly/a;->f(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V

    invoke-virtual {p0, p2}, Lc0/a;->K(Landroid/view/accessibility/AccessibilityEvent;)V

    return-void
.end method

.method public g(Landroid/view/View;Lz/c;)V
    .registers 3

    invoke-super {p0, p1, p2}, Ly/a;->g(Landroid/view/View;Lz/c;)V

    invoke-virtual {p0, p2}, Lc0/a;->M(Lz/c;)V

    return-void
.end method

.method public final o(I)Z
    .registers 4

    iget v0, p0, Lc0/a;->l:I

    const/4 v1, 0x0

    if-eq v0, p1, :cond_6

    return v1

    :cond_6
    const/high16 v0, -0x80000000

    iput v0, p0, Lc0/a;->l:I

    invoke-virtual {p0, p1, v1}, Lc0/a;->O(IZ)V

    const/16 v0, 0x8

    invoke-virtual {p0, p1, v0}, Lc0/a;->U(II)Z

    const/4 p1, 0x1

    return p1
.end method

.method public final v(Landroid/view/MotionEvent;)Z
    .registers 7

    iget-object v0, p0, Lc0/a;->h:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_42

    iget-object v0, p0, Lc0/a;->h:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v0

    if-nez v0, :cond_14

    goto/32 :goto_42

    :cond_14
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v2, 0x7

    const/4 v3, 0x1

    const/high16 v4, -0x80000000

    if-eq v0, v2, :cond_30

    const/16 v2, 0x9

    if-eq v0, v2, :cond_30

    const/16 p1, 0xa

    if-eq v0, p1, :cond_27

    return v1

    :cond_27
    iget p1, p0, Lc0/a;->m:I

    if-eq p1, v4, :cond_2f

    invoke-direct {p0, v4}, Lc0/a;->V(I)V

    return v3

    :cond_2f
    return v1

    :cond_30
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result p1

    invoke-virtual {p0, v0, p1}, Lc0/a;->B(FF)I

    move-result p1

    invoke-direct {p0, p1}, Lc0/a;->V(I)V

    if-eq p1, v4, :cond_42

    move v1, v3

    :cond_42
    :goto_42
    return v1
.end method

.method public final w(Landroid/view/KeyEvent;)Z
    .registers 8

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eq v0, v2, :cond_68

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    move-result v0

    const/16 v3, 0x3d

    const/4 v4, 0x0

    if-eq v0, v3, :cond_50

    const/16 v3, 0x42

    if-eq v0, v3, :cond_3d

    packed-switch v0, :pswitch_data_6a

    goto/32 :goto_68

    :pswitch_1b
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    move-result v3

    if-eqz v3, :cond_68

    invoke-static {v0}, Lc0/a;->F(I)I

    move-result v0

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result p1

    add-int/2addr p1, v2

    move v3, v1

    :goto_2b
    if-ge v1, p1, :cond_39

    invoke-direct {p0, v0, v4}, Lc0/a;->G(ILandroid/graphics/Rect;)Z

    move-result v5

    if-eqz v5, :cond_39

    add-int/lit8 v1, v1, 0x1

    move v3, v2

    goto/32 :goto_2b

    :cond_39
    move v1, v3

    goto/32 :goto_68

    :cond_3d
    :pswitch_3d
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    move-result v0

    if-eqz v0, :cond_68

    invoke-virtual {p1}, Landroid/view/KeyEvent;->getRepeatCount()I

    move-result p1

    if-nez p1, :cond_68

    invoke-direct {p0}, Lc0/a;->p()Z

    move v1, v2

    goto/32 :goto_68

    :cond_50
    invoke-virtual {p1}, Landroid/view/KeyEvent;->hasNoModifiers()Z

    move-result v0

    if-eqz v0, :cond_5e

    const/4 p1, 0x2

    invoke-direct {p0, p1, v4}, Lc0/a;->G(ILandroid/graphics/Rect;)Z

    move-result v1

    goto/32 :goto_68

    :cond_5e
    invoke-virtual {p1, v2}, Landroid/view/KeyEvent;->hasModifiers(I)Z

    move-result p1

    if-eqz p1, :cond_68

    invoke-direct {p0, v2, v4}, Lc0/a;->G(ILandroid/graphics/Rect;)Z

    move-result v1

    :cond_68
    :goto_68
    return v1

    nop

    :pswitch_data_6a
    .packed-switch 0x13
        :pswitch_1b
        :pswitch_1b
        :pswitch_1b
        :pswitch_1b
        :pswitch_3d
    .end packed-switch
.end method

.method public final x()I
    .registers 2

    iget v0, p0, Lc0/a;->k:I

    return v0
.end method
