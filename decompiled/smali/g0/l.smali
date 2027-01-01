.class public abstract Lg0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg0/l$e;,
        Lg0/l$d;,
        Lg0/l$f;
    }
.end annotation


# static fields
.field private static final H:[I

.field private static final I:Lg0/g;

.field private static J:Ljava/lang/ThreadLocal;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ThreadLocal<",
            "Lk/a<",
            "Landroid/animation/Animator;",
            "Lg0/l$d;",
            ">;>;"
        }
    .end annotation
.end field


# instance fields
.field private A:Z

.field private B:Z

.field private C:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lg0/l$f;",
            ">;"
        }
    .end annotation
.end field

.field private D:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/animation/Animator;",
            ">;"
        }
    .end annotation
.end field

.field private E:Lg0/l$e;

.field private F:Lk/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk/a<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private G:Lg0/g;

.field private b:Ljava/lang/String;

.field private c:J

.field d:J

.field private e:Landroid/animation/TimeInterpolator;

.field f:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field private j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private l:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field private m:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private n:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private o:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private p:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field

.field private q:Lg0/s;

.field private r:Lg0/s;

.field s:Lg0/p;

.field private t:[I

.field private u:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lg0/r;",
            ">;"
        }
    .end annotation
.end field

.field private v:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lg0/r;",
            ">;"
        }
    .end annotation
.end field

.field private w:Landroid/view/ViewGroup;

.field x:Z

.field y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/animation/Animator;",
            ">;"
        }
    .end annotation
.end field

.field private z:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x4

    new-array v0, v0, [I

    fill-array-data v0, :array_18

    sput-object v0, Lg0/l;->H:[I

    new-instance v0, Lg0/l$a;

    invoke-direct {v0}, Lg0/l$a;-><init>()V

    sput-object v0, Lg0/l;->I:Lg0/g;

    new-instance v0, Ljava/lang/ThreadLocal;

    invoke-direct {v0}, Ljava/lang/ThreadLocal;-><init>()V

    sput-object v0, Lg0/l;->J:Ljava/lang/ThreadLocal;

    return-void

    nop

    :array_18
    .array-data 4
        0x2
        0x1
        0x3
        0x4
    .end array-data
.end method

.method public constructor <init>()V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lg0/l;->b:Ljava/lang/String;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lg0/l;->c:J

    iput-wide v0, p0, Lg0/l;->d:J

    const/4 v0, 0x0

    iput-object v0, p0, Lg0/l;->e:Landroid/animation/TimeInterpolator;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lg0/l;->f:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lg0/l;->g:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->h:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->i:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->j:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->k:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->l:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->m:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->n:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->o:Ljava/util/ArrayList;

    iput-object v0, p0, Lg0/l;->p:Ljava/util/ArrayList;

    new-instance v1, Lg0/s;

    invoke-direct {v1}, Lg0/s;-><init>()V

    iput-object v1, p0, Lg0/l;->q:Lg0/s;

    new-instance v1, Lg0/s;

    invoke-direct {v1}, Lg0/s;-><init>()V

    iput-object v1, p0, Lg0/l;->r:Lg0/s;

    iput-object v0, p0, Lg0/l;->s:Lg0/p;

    sget-object v1, Lg0/l;->H:[I

    iput-object v1, p0, Lg0/l;->t:[I

    iput-object v0, p0, Lg0/l;->w:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lg0/l;->x:Z

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, p0, Lg0/l;->y:Ljava/util/ArrayList;

    iput v1, p0, Lg0/l;->z:I

    iput-boolean v1, p0, Lg0/l;->A:Z

    iput-boolean v1, p0, Lg0/l;->B:Z

    iput-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lg0/l;->D:Ljava/util/ArrayList;

    sget-object v0, Lg0/l;->I:Lg0/g;

    iput-object v0, p0, Lg0/l;->G:Lg0/g;

    return-void
.end method

.method private static I(Lg0/r;Lg0/r;Ljava/lang/String;)Z
    .registers 3

    iget-object p0, p0, Lg0/r;->a:Ljava/util/Map;

    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    iget-object p1, p1, Lg0/r;->a:Ljava/util/Map;

    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 p2, 0x1

    if-nez p0, :cond_15

    if-nez p1, :cond_15

    const/4 p2, 0x0

    goto/32 :goto_21

    :cond_15
    if-eqz p0, :cond_21

    if-nez p1, :cond_1c

    goto/32 :goto_21

    :cond_1c
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    xor-int/2addr p2, p0

    :cond_21
    :goto_21
    return p2
.end method

.method private J(Lk/a;Lk/a;Landroid/util/SparseArray;Landroid/util/SparseArray;)V
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;",
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_5
    if-ge v1, v0, :cond_4c

    invoke-virtual {p3, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_47

    invoke-virtual {p0, v2}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_47

    invoke-virtual {p3, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v3

    invoke-virtual {p4, v3}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_47

    invoke-virtual {p0, v3}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_47

    invoke-virtual {p1, v2}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg0/r;

    invoke-virtual {p2, v3}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/r;

    if-eqz v4, :cond_47

    if-eqz v5, :cond_47

    iget-object v6, p0, Lg0/l;->u:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Lg0/l;->v:Ljava/util/ArrayList;

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1, v2}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v3}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_47
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_5

    :cond_4c
    return-void
.end method

.method private K(Lk/a;Lk/a;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p1}, Lk/g;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_6
    if-ltz v0, :cond_3b

    invoke-virtual {p1, v0}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    if-eqz v1, :cond_36

    invoke-virtual {p0, v1}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_36

    invoke-virtual {p2, v1}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg0/r;

    if-eqz v1, :cond_36

    iget-object v2, v1, Lg0/r;->b:Landroid/view/View;

    invoke-virtual {p0, v2}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_36

    invoke-virtual {p1, v0}, Lk/g;->k(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg0/r;

    iget-object v3, p0, Lg0/l;->u:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Lg0/l;->v:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_36
    add-int/lit8 v0, v0, -0x1

    goto/32 :goto_6

    :cond_3b
    return-void
.end method

.method private L(Lk/a;Lk/a;Lk/d;Lk/d;)V
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/d<",
            "Landroid/view/View;",
            ">;",
            "Lk/d<",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p3}, Lk/d;->m()I

    move-result v0

    const/4 v1, 0x0

    :goto_5
    if-ge v1, v0, :cond_4c

    invoke-virtual {p3, v1}, Lk/d;->n(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_47

    invoke-virtual {p0, v2}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_47

    invoke-virtual {p3, v1}, Lk/d;->h(I)J

    move-result-wide v3

    invoke-virtual {p4, v3, v4}, Lk/d;->e(J)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_47

    invoke-virtual {p0, v3}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_47

    invoke-virtual {p1, v2}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg0/r;

    invoke-virtual {p2, v3}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/r;

    if-eqz v4, :cond_47

    if-eqz v5, :cond_47

    iget-object v6, p0, Lg0/l;->u:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Lg0/l;->v:Ljava/util/ArrayList;

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1, v2}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v3}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_47
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_5

    :cond_4c
    return-void
.end method

.method private M(Lk/a;Lk/a;Lk/a;Lk/a;)V
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/a<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;",
            "Lk/a<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;)V"
        }
    .end annotation

    invoke-virtual {p3}, Lk/g;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_5
    if-ge v1, v0, :cond_4c

    invoke-virtual {p3, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/View;

    if-eqz v2, :cond_47

    invoke-virtual {p0, v2}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v3

    if-eqz v3, :cond_47

    invoke-virtual {p3, v1}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {p4, v3}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_47

    invoke-virtual {p0, v3}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_47

    invoke-virtual {p1, v2}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg0/r;

    invoke-virtual {p2, v3}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/r;

    if-eqz v4, :cond_47

    if-eqz v5, :cond_47

    iget-object v6, p0, Lg0/l;->u:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Lg0/l;->v:Ljava/util/ArrayList;

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1, v2}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v3}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_47
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_5

    :cond_4c
    return-void
.end method

.method private N(Lg0/s;Lg0/s;)V
    .registers 8

    new-instance v0, Lk/a;

    iget-object v1, p1, Lg0/s;->a:Lk/a;

    invoke-direct {v0, v1}, Lk/a;-><init>(Lk/g;)V

    new-instance v1, Lk/a;

    iget-object v2, p2, Lg0/s;->a:Lk/a;

    invoke-direct {v1, v2}, Lk/a;-><init>(Lk/g;)V

    const/4 v2, 0x0

    :goto_f
    iget-object v3, p0, Lg0/l;->t:[I

    array-length v4, v3

    if-ge v2, v4, :cond_4b

    aget v3, v3, v2

    const/4 v4, 0x1

    if-eq v3, v4, :cond_43

    const/4 v4, 0x2

    if-eq v3, v4, :cond_39

    const/4 v4, 0x3

    if-eq v3, v4, :cond_2f

    const/4 v4, 0x4

    if-eq v3, v4, :cond_25

    goto/32 :goto_46

    :cond_25
    iget-object v3, p1, Lg0/s;->c:Lk/d;

    iget-object v4, p2, Lg0/s;->c:Lk/d;

    invoke-direct {p0, v0, v1, v3, v4}, Lg0/l;->L(Lk/a;Lk/a;Lk/d;Lk/d;)V

    goto/32 :goto_46

    :cond_2f
    iget-object v3, p1, Lg0/s;->b:Landroid/util/SparseArray;

    iget-object v4, p2, Lg0/s;->b:Landroid/util/SparseArray;

    invoke-direct {p0, v0, v1, v3, v4}, Lg0/l;->J(Lk/a;Lk/a;Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    goto/32 :goto_46

    :cond_39
    iget-object v3, p1, Lg0/s;->d:Lk/a;

    iget-object v4, p2, Lg0/s;->d:Lk/a;

    invoke-direct {p0, v0, v1, v3, v4}, Lg0/l;->M(Lk/a;Lk/a;Lk/a;Lk/a;)V

    goto/32 :goto_46

    :cond_43
    invoke-direct {p0, v0, v1}, Lg0/l;->K(Lk/a;Lk/a;)V

    :goto_46
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_f

    :cond_4b
    invoke-direct {p0, v0, v1}, Lg0/l;->c(Lk/a;Lk/a;)V

    return-void
.end method

.method private T(Landroid/animation/Animator;Lk/a;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/animation/Animator;",
            "Lk/a<",
            "Landroid/animation/Animator;",
            "Lg0/l$d;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_d

    new-instance v0, Lg0/l$b;

    invoke-direct {v0, p0, p2}, Lg0/l$b;-><init>(Lg0/l;Lk/a;)V

    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {p0, p1}, Lg0/l;->e(Landroid/animation/Animator;)V

    :cond_d
    return-void
.end method

.method private c(Lk/a;Lk/a;)V
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;",
            "Lk/a<",
            "Landroid/view/View;",
            "Lg0/r;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    move v1, v0

    :goto_2
    invoke-virtual {p1}, Lk/g;->size()I

    move-result v2

    const/4 v3, 0x0

    if-ge v1, v2, :cond_26

    invoke-virtual {p1, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg0/r;

    iget-object v4, v2, Lg0/r;->b:Landroid/view/View;

    invoke-virtual {p0, v4}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v4

    if-eqz v4, :cond_21

    iget-object v4, p0, Lg0/l;->u:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Lg0/l;->v:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_21
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_2

    :cond_26
    :goto_26
    invoke-virtual {p2}, Lk/g;->size()I

    move-result p1

    if-ge v0, p1, :cond_49

    invoke-virtual {p2, v0}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lg0/r;

    iget-object v1, p1, Lg0/r;->b:Landroid/view/View;

    invoke-virtual {p0, v1}, Lg0/l;->H(Landroid/view/View;)Z

    move-result v1

    if-eqz v1, :cond_44

    iget-object v1, p0, Lg0/l;->v:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Lg0/l;->u:Ljava/util/ArrayList;

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_44
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_26

    :cond_49
    return-void
.end method

.method private static d(Lg0/s;Landroid/view/View;Lg0/r;)V
    .registers 6

    iget-object v0, p0, Lg0/s;->a:Lk/a;

    invoke-virtual {v0, p1, p2}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p2

    const/4 v0, 0x0

    if-ltz p2, :cond_21

    iget-object v1, p0, Lg0/s;->b:Landroid/util/SparseArray;

    invoke-virtual {v1, p2}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v1

    if-ltz v1, :cond_1c

    iget-object v1, p0, Lg0/s;->b:Landroid/util/SparseArray;

    invoke-virtual {v1, p2, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/32 :goto_21

    :cond_1c
    iget-object v1, p0, Lg0/s;->b:Landroid/util/SparseArray;

    invoke-virtual {v1, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_21
    :goto_21
    invoke-static {p1}, Ly/p;->z(Landroid/view/View;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_3c

    iget-object v1, p0, Lg0/s;->d:Lk/a;

    invoke-virtual {v1, p2}, Lk/g;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_37

    iget-object v1, p0, Lg0/s;->d:Lk/a;

    invoke-virtual {v1, p2, v0}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/32 :goto_3c

    :cond_37
    iget-object v1, p0, Lg0/s;->d:Lk/a;

    invoke-virtual {v1, p2, p1}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3c
    :goto_3c
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    instance-of p2, p2, Landroid/widget/ListView;

    if-eqz p2, :cond_83

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    check-cast p2, Landroid/widget/ListView;

    invoke-virtual {p2}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v1

    invoke-interface {v1}, Landroid/widget/ListAdapter;->hasStableIds()Z

    move-result v1

    if-eqz v1, :cond_83

    invoke-virtual {p2, p1}, Landroid/widget/ListView;->getPositionForView(Landroid/view/View;)I

    move-result v1

    invoke-virtual {p2, v1}, Landroid/widget/ListView;->getItemIdAtPosition(I)J

    move-result-wide v1

    iget-object p2, p0, Lg0/s;->c:Lk/d;

    invoke-virtual {p2, v1, v2}, Lk/d;->g(J)I

    move-result p2

    if-ltz p2, :cond_7a

    iget-object p1, p0, Lg0/s;->c:Lk/d;

    invoke-virtual {p1, v1, v2}, Lk/d;->e(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    if-eqz p1, :cond_83

    const/4 p2, 0x0

    invoke-static {p1, p2}, Ly/p;->i0(Landroid/view/View;Z)V

    iget-object p0, p0, Lg0/s;->c:Lk/d;

    invoke-virtual {p0, v1, v2, v0}, Lk/d;->j(JLjava/lang/Object;)V

    goto/32 :goto_83

    :cond_7a
    const/4 p2, 0x1

    invoke-static {p1, p2}, Ly/p;->i0(Landroid/view/View;Z)V

    iget-object p0, p0, Lg0/s;->c:Lk/d;

    invoke-virtual {p0, v1, v2, p1}, Lk/d;->j(JLjava/lang/Object;)V

    :cond_83
    :goto_83
    return-void
.end method

.method private h(Landroid/view/View;Z)V
    .registers 8

    if-nez p1, :cond_3

    return-void

    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    iget-object v1, p0, Lg0/l;->j:Ljava/util/ArrayList;

    if-eqz v1, :cond_16

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_16

    return-void

    :cond_16
    iget-object v1, p0, Lg0/l;->k:Ljava/util/ArrayList;

    if-eqz v1, :cond_21

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    return-void

    :cond_21
    iget-object v1, p0, Lg0/l;->l:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v1, :cond_41

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    move v3, v2

    :goto_2b
    if-ge v3, v1, :cond_41

    iget-object v4, p0, Lg0/l;->l:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Class;

    invoke-virtual {v4, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3c

    return-void

    :cond_3c
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_2b

    :cond_41
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v1

    instance-of v1, v1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_6d

    new-instance v1, Lg0/r;

    invoke-direct {v1, p1}, Lg0/r;-><init>(Landroid/view/View;)V

    if-eqz p2, :cond_56

    invoke-virtual {p0, v1}, Lg0/l;->k(Lg0/r;)V

    goto/32 :goto_59

    :cond_56
    invoke-virtual {p0, v1}, Lg0/l;->g(Lg0/r;)V

    :goto_59
    iget-object v3, v1, Lg0/r;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, v1}, Lg0/l;->j(Lg0/r;)V

    if-eqz p2, :cond_68

    iget-object v3, p0, Lg0/l;->q:Lg0/s;

    goto/32 :goto_6a

    :cond_68
    iget-object v3, p0, Lg0/l;->r:Lg0/s;

    :goto_6a
    invoke-static {v3, p1, v1}, Lg0/l;->d(Lg0/s;Landroid/view/View;Lg0/r;)V

    :cond_6d
    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_be

    iget-object v1, p0, Lg0/l;->n:Ljava/util/ArrayList;

    if-eqz v1, :cond_80

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_80

    return-void

    :cond_80
    iget-object v0, p0, Lg0/l;->o:Ljava/util/ArrayList;

    if-eqz v0, :cond_8b

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8b

    return-void

    :cond_8b
    iget-object v0, p0, Lg0/l;->p:Ljava/util/ArrayList;

    if-eqz v0, :cond_aa

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    move v1, v2

    :goto_94
    if-ge v1, v0, :cond_aa

    iget-object v3, p0, Lg0/l;->p:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Class;

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a5

    return-void

    :cond_a5
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_94

    :cond_aa
    check-cast p1, Landroid/view/ViewGroup;

    :goto_ac
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v2, v0, :cond_be

    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lg0/l;->h(Landroid/view/View;Z)V

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_ac

    :cond_be
    return-void
.end method

.method private static y()Lk/a;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lk/a<",
            "Landroid/animation/Animator;",
            "Lg0/l$d;",
            ">;"
        }
    .end annotation

    sget-object v0, Lg0/l;->J:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk/a;

    if-nez v0, :cond_14

    new-instance v0, Lk/a;

    invoke-direct {v0}, Lk/a;-><init>()V

    sget-object v1, Lg0/l;->J:Ljava/lang/ThreadLocal;

    invoke-virtual {v1, v0}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_14
    return-object v0
.end method


# virtual methods
.method public A()Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lg0/l;->f:Ljava/util/ArrayList;

    return-object v0
.end method

.method public B()Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lg0/l;->h:Ljava/util/ArrayList;

    return-object v0
.end method

.method public C()Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation

    iget-object v0, p0, Lg0/l;->i:Ljava/util/ArrayList;

    return-object v0
.end method

.method public D()Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    return-object v0
.end method

.method public E()[Ljava/lang/String;
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public F(Landroid/view/View;Z)Lg0/r;
    .registers 4

    iget-object v0, p0, Lg0/l;->s:Lg0/p;

    if-eqz v0, :cond_9

    invoke-virtual {v0, p1, p2}, Lg0/l;->F(Landroid/view/View;Z)Lg0/r;

    move-result-object p1

    return-object p1

    :cond_9
    if-eqz p2, :cond_10

    iget-object p2, p0, Lg0/l;->q:Lg0/s;

    goto/32 :goto_12

    :cond_10
    iget-object p2, p0, Lg0/l;->r:Lg0/s;

    :goto_12
    iget-object p2, p2, Lg0/s;->a:Lk/a;

    invoke-virtual {p2, p1}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lg0/r;

    return-object p1
.end method

.method public G(Lg0/r;Lg0/r;)Z
    .registers 9

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_3d

    if-eqz p2, :cond_3d

    invoke-virtual {p0}, Lg0/l;->E()[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_20

    array-length v3, v2

    move v4, v0

    :goto_e
    if-ge v4, v3, :cond_3d

    aget-object v5, v2, v4

    invoke-static {p1, p2, v5}, Lg0/l;->I(Lg0/r;Lg0/r;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_1b

    goto/32 :goto_3c

    :cond_1b
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_e

    :cond_20
    iget-object v2, p1, Lg0/r;->a:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {p1, p2, v3}, Lg0/l;->I(Lg0/r;Lg0/r;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_2a

    :goto_3c
    move v0, v1

    :cond_3d
    return v0
.end method

.method H(Landroid/view/View;)Z
    .registers 7

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    iget-object v1, p0, Lg0/l;->j:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v1, :cond_14

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    return v2

    :cond_14
    iget-object v1, p0, Lg0/l;->k:Ljava/util/ArrayList;

    if-eqz v1, :cond_1f

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1f

    return v2

    :cond_1f
    iget-object v1, p0, Lg0/l;->l:Ljava/util/ArrayList;

    if-eqz v1, :cond_3e

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    move v3, v2

    :goto_28
    if-ge v3, v1, :cond_3e

    iget-object v4, p0, Lg0/l;->l:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Class;

    invoke-virtual {v4, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_39

    return v2

    :cond_39
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_28

    :cond_3e
    iget-object v1, p0, Lg0/l;->m:Ljava/util/ArrayList;

    if-eqz v1, :cond_55

    invoke-static {p1}, Ly/p;->z(Landroid/view/View;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_55

    iget-object v1, p0, Lg0/l;->m:Ljava/util/ArrayList;

    invoke-static {p1}, Ly/p;->z(Landroid/view/View;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_55

    return v2

    :cond_55
    iget-object v1, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x1

    if-nez v1, :cond_7b

    iget-object v1, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-nez v1, :cond_7b

    iget-object v1, p0, Lg0/l;->i:Ljava/util/ArrayList;

    if-eqz v1, :cond_70

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_7b

    :cond_70
    iget-object v1, p0, Lg0/l;->h:Ljava/util/ArrayList;

    if-eqz v1, :cond_7a

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_7b

    :cond_7a
    return v3

    :cond_7b
    iget-object v1, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c3

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_92

    goto/32 :goto_c3

    :cond_92
    iget-object v0, p0, Lg0/l;->h:Ljava/util/ArrayList;

    if-eqz v0, :cond_a1

    invoke-static {p1}, Ly/p;->z(Landroid/view/View;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a1

    return v3

    :cond_a1
    iget-object v0, p0, Lg0/l;->i:Ljava/util/ArrayList;

    if-eqz v0, :cond_c2

    move v0, v2

    :goto_a6
    iget-object v1, p0, Lg0/l;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_c2

    iget-object v1, p0, Lg0/l;->i:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Class;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_bd

    return v3

    :cond_bd
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_a6

    :cond_c2
    return v2

    :cond_c3
    :goto_c3
    return v3
.end method

.method public O(Landroid/view/View;)V
    .registers 7

    iget-boolean v0, p0, Lg0/l;->B:Z

    if-nez v0, :cond_5d

    invoke-static {}, Lg0/l;->y()Lk/a;

    move-result-object v0

    invoke-virtual {v0}, Lk/g;->size()I

    move-result v1

    invoke-static {p1}, Lg0/y;->d(Landroid/view/View;)Lg0/h0;

    move-result-object p1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    :goto_12
    if-ltz v1, :cond_34

    invoke-virtual {v0, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg0/l$d;

    iget-object v4, v3, Lg0/l$d;->a:Landroid/view/View;

    if-eqz v4, :cond_2f

    iget-object v3, v3, Lg0/l$d;->d:Lg0/h0;

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2f

    invoke-virtual {v0, v1}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/animation/Animator;

    invoke-static {v3}, Lg0/a;->b(Landroid/animation/Animator;)V

    :cond_2f
    add-int/lit8 v1, v1, -0x1

    goto/32 :goto_12

    :cond_34
    iget-object p1, p0, Lg0/l;->C:Ljava/util/ArrayList;

    if-eqz p1, :cond_5b

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_5b

    iget-object p1, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_4b
    if-ge v1, v0, :cond_5b

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg0/l$f;

    invoke-interface {v3, p0}, Lg0/l$f;->d(Lg0/l;)V

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_4b

    :cond_5b
    iput-boolean v2, p0, Lg0/l;->A:Z

    :cond_5d
    return-void
.end method

.method P(Landroid/view/ViewGroup;)V
    .registers 12

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lg0/l;->u:Ljava/util/ArrayList;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lg0/l;->v:Ljava/util/ArrayList;

    iget-object v0, p0, Lg0/l;->q:Lg0/s;

    iget-object v1, p0, Lg0/l;->r:Lg0/s;

    invoke-direct {p0, v0, v1}, Lg0/l;->N(Lg0/s;Lg0/s;)V

    invoke-static {}, Lg0/l;->y()Lk/a;

    move-result-object v0

    invoke-virtual {v0}, Lk/g;->size()I

    move-result v1

    invoke-static {p1}, Lg0/y;->d(Landroid/view/View;)Lg0/h0;

    move-result-object v2

    const/4 v3, 0x1

    sub-int/2addr v1, v3

    :goto_23
    if-ltz v1, :cond_8c

    invoke-virtual {v0, v1}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/animation/Animator;

    if-eqz v4, :cond_87

    invoke-virtual {v0, v4}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/l$d;

    if-eqz v5, :cond_87

    iget-object v6, v5, Lg0/l$d;->a:Landroid/view/View;

    if-eqz v6, :cond_87

    iget-object v6, v5, Lg0/l$d;->d:Lg0/h0;

    invoke-virtual {v2, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_87

    iget-object v6, v5, Lg0/l$d;->c:Lg0/r;

    iget-object v7, v5, Lg0/l$d;->a:Landroid/view/View;

    invoke-virtual {p0, v7, v3}, Lg0/l;->F(Landroid/view/View;Z)Lg0/r;

    move-result-object v8

    invoke-virtual {p0, v7, v3}, Lg0/l;->u(Landroid/view/View;Z)Lg0/r;

    move-result-object v9

    if-nez v8, :cond_5c

    if-nez v9, :cond_5c

    iget-object v9, p0, Lg0/l;->r:Lg0/s;

    iget-object v9, v9, Lg0/s;->a:Lk/a;

    invoke-virtual {v9, v7}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object v9, v7

    check-cast v9, Lg0/r;

    :cond_5c
    if-nez v8, :cond_60

    if-eqz v9, :cond_6c

    :cond_60
    iget-object v5, v5, Lg0/l$d;->e:Lg0/l;

    invoke-virtual {v5, v6, v9}, Lg0/l;->G(Lg0/r;Lg0/r;)Z

    move-result v5

    if-eqz v5, :cond_6c

    move v5, v3

    goto/32 :goto_6d

    :cond_6c
    const/4 v5, 0x0

    :goto_6d
    if-eqz v5, :cond_87

    invoke-virtual {v4}, Landroid/animation/Animator;->isRunning()Z

    move-result v5

    if-nez v5, :cond_84

    invoke-virtual {v4}, Landroid/animation/Animator;->isStarted()Z

    move-result v5

    if-eqz v5, :cond_7e

    goto/32 :goto_84

    :cond_7e
    invoke-virtual {v0, v4}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto/32 :goto_87

    :cond_84
    :goto_84
    invoke-virtual {v4}, Landroid/animation/Animator;->cancel()V

    :cond_87
    :goto_87
    add-int/lit8 v1, v1, -0x1

    goto/32 :goto_23

    :cond_8c
    iget-object v6, p0, Lg0/l;->q:Lg0/s;

    iget-object v7, p0, Lg0/l;->r:Lg0/s;

    iget-object v8, p0, Lg0/l;->u:Ljava/util/ArrayList;

    iget-object v9, p0, Lg0/l;->v:Ljava/util/ArrayList;

    move-object v4, p0

    move-object v5, p1

    invoke-virtual/range {v4 .. v9}, Lg0/l;->p(Landroid/view/ViewGroup;Lg0/s;Lg0/s;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    invoke-virtual {p0}, Lg0/l;->U()V

    return-void
.end method

.method public Q(Lg0/l$f;)Lg0/l;
    .registers 3

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    if-nez v0, :cond_5

    return-object p0

    :cond_5
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object p1, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-nez p1, :cond_13

    const/4 p1, 0x0

    iput-object p1, p0, Lg0/l;->C:Ljava/util/ArrayList;

    :cond_13
    return-object p0
.end method

.method public R(Landroid/view/View;)Lg0/l;
    .registers 3

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public S(Landroid/view/View;)V
    .registers 7

    iget-boolean v0, p0, Lg0/l;->A:Z

    if-eqz v0, :cond_62

    iget-boolean v0, p0, Lg0/l;->B:Z

    const/4 v1, 0x0

    if-nez v0, :cond_60

    invoke-static {}, Lg0/l;->y()Lk/a;

    move-result-object v0

    invoke-virtual {v0}, Lk/g;->size()I

    move-result v2

    invoke-static {p1}, Lg0/y;->d(Landroid/view/View;)Lg0/h0;

    move-result-object p1

    add-int/lit8 v2, v2, -0x1

    :goto_17
    if-ltz v2, :cond_39

    invoke-virtual {v0, v2}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg0/l$d;

    iget-object v4, v3, Lg0/l$d;->a:Landroid/view/View;

    if-eqz v4, :cond_34

    iget-object v3, v3, Lg0/l$d;->d:Lg0/h0;

    invoke-virtual {p1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_34

    invoke-virtual {v0, v2}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/animation/Animator;

    invoke-static {v3}, Lg0/a;->c(Landroid/animation/Animator;)V

    :cond_34
    add-int/lit8 v2, v2, -0x1

    goto/32 :goto_17

    :cond_39
    iget-object p1, p0, Lg0/l;->C:Ljava/util/ArrayList;

    if-eqz p1, :cond_60

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    if-lez p1, :cond_60

    iget-object p1, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v0

    move v2, v1

    :goto_50
    if-ge v2, v0, :cond_60

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg0/l$f;

    invoke-interface {v3, p0}, Lg0/l$f;->e(Lg0/l;)V

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_50

    :cond_60
    iput-boolean v1, p0, Lg0/l;->A:Z

    :cond_62
    return-void
.end method

.method protected U()V
    .registers 5

    invoke-virtual {p0}, Lg0/l;->b0()V

    invoke-static {}, Lg0/l;->y()Lk/a;

    move-result-object v0

    iget-object v1, p0, Lg0/l;->D:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_d
    :goto_d
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_28

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/animation/Animator;

    invoke-virtual {v0, v2}, Lk/g;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-virtual {p0}, Lg0/l;->b0()V

    invoke-direct {p0, v2, v0}, Lg0/l;->T(Landroid/animation/Animator;Lk/a;)V

    goto/32 :goto_d

    :cond_28
    iget-object v0, p0, Lg0/l;->D:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p0}, Lg0/l;->q()V

    return-void
.end method

.method public V(J)Lg0/l;
    .registers 3

    iput-wide p1, p0, Lg0/l;->d:J

    return-object p0
.end method

.method public W(Lg0/l$e;)V
    .registers 2

    iput-object p1, p0, Lg0/l;->E:Lg0/l$e;

    return-void
.end method

.method public X(Landroid/animation/TimeInterpolator;)Lg0/l;
    .registers 2

    iput-object p1, p0, Lg0/l;->e:Landroid/animation/TimeInterpolator;

    return-object p0
.end method

.method public Y(Lg0/g;)V
    .registers 2

    if-nez p1, :cond_4

    sget-object p1, Lg0/l;->I:Lg0/g;

    :cond_4
    iput-object p1, p0, Lg0/l;->G:Lg0/g;

    return-void
.end method

.method public Z(Lg0/o;)V
    .registers 2

    return-void
.end method

.method public a(Lg0/l$f;)Lg0/l;
    .registers 3

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    if-nez v0, :cond_b

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    :cond_b
    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public a0(J)Lg0/l;
    .registers 3

    iput-wide p1, p0, Lg0/l;->c:J

    return-object p0
.end method

.method public b(Landroid/view/View;)Lg0/l;
    .registers 3

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method protected b0()V
    .registers 6

    iget v0, p0, Lg0/l;->z:I

    if-nez v0, :cond_2e

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    const/4 v1, 0x0

    if-eqz v0, :cond_2c

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_2c

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    move v3, v1

    :goto_1c
    if-ge v3, v2, :cond_2c

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg0/l$f;

    invoke-interface {v4, p0}, Lg0/l$f;->a(Lg0/l;)V

    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_1c

    :cond_2c
    iput-boolean v1, p0, Lg0/l;->B:Z

    :cond_2e
    iget v0, p0, Lg0/l;->z:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lg0/l;->z:I

    return-void
.end method

.method c0(Ljava/lang/String;)Ljava/lang/String;
    .registers 8

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "@"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ": "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-wide v0, p0, Lg0/l;->d:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    const-string/jumbo v1, ") "

    if-eqz v0, :cond_50

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "dur("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, p0, Lg0/l;->d:J

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_50
    iget-wide v4, p0, Lg0/l;->c:J

    cmp-long v0, v4, v2

    if-eqz v0, :cond_6f

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "dly("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lg0/l;->c:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_6f
    iget-object v0, p0, Lg0/l;->e:Landroid/animation/TimeInterpolator;

    if-eqz v0, :cond_8c

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "interp("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lg0/l;->e:Landroid/animation/TimeInterpolator;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_8c
    iget-object v0, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-gtz v0, :cond_9c

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_139

    :cond_9c
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "tgts("

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const-string/jumbo v1, ", "

    const/4 v2, 0x0

    if-lez v0, :cond_ed

    move v0, v2

    :goto_ba
    iget-object v3, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v0, v3, :cond_ed

    if-lez v0, :cond_d3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_d3
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_ba

    :cond_ed
    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_128

    :goto_f5
    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v2, v0, :cond_128

    if-lez v2, :cond_10e

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_10e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_f5

    :cond_128
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :cond_139
    return-object p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .registers 2

    invoke-virtual {p0}, Lg0/l;->n()Lg0/l;

    move-result-object v0

    return-object v0
.end method

.method protected e(Landroid/animation/Animator;)V
    .registers 6

    if-nez p1, :cond_8

    invoke-virtual {p0}, Lg0/l;->q()V

    goto/32 :goto_45

    :cond_8
    invoke-virtual {p0}, Lg0/l;->r()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_19

    invoke-virtual {p0}, Lg0/l;->r()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    :cond_19
    invoke-virtual {p0}, Lg0/l;->z()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_2d

    invoke-virtual {p0}, Lg0/l;->z()J

    move-result-wide v0

    invoke-virtual {p1}, Landroid/animation/Animator;->getStartDelay()J

    move-result-wide v2

    add-long/2addr v0, v2

    invoke-virtual {p1, v0, v1}, Landroid/animation/Animator;->setStartDelay(J)V

    :cond_2d
    invoke-virtual {p0}, Lg0/l;->t()Landroid/animation/TimeInterpolator;

    move-result-object v0

    if-eqz v0, :cond_3a

    invoke-virtual {p0}, Lg0/l;->t()Landroid/animation/TimeInterpolator;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/animation/Animator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    :cond_3a
    new-instance v0, Lg0/l$c;

    invoke-direct {v0, p0}, Lg0/l$c;-><init>(Lg0/l;)V

    invoke-virtual {p1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    invoke-virtual {p1}, Landroid/animation/Animator;->start()V

    :goto_45
    return-void
.end method

.method protected f()V
    .registers 5

    iget-object v0, p0, Lg0/l;->y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_8
    if-ltz v0, :cond_1a

    iget-object v1, p0, Lg0/l;->y:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/animation/Animator;

    invoke-virtual {v1}, Landroid/animation/Animator;->cancel()V

    add-int/lit8 v0, v0, -0x1

    goto/32 :goto_8

    :cond_1a
    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    if-eqz v0, :cond_41

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_41

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_31
    if-ge v2, v1, :cond_41

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg0/l$f;

    invoke-interface {v3, p0}, Lg0/l$f;->b(Lg0/l;)V

    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_31

    :cond_41
    return-void
.end method

.method public abstract g(Lg0/r;)V
.end method

.method j(Lg0/r;)V
    .registers 2

    return-void
.end method

.method public abstract k(Lg0/r;)V
.end method

.method l(Landroid/view/ViewGroup;Z)V
    .registers 8

    invoke-virtual {p0, p2}, Lg0/l;->m(Z)V

    iget-object v0, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    if-gtz v0, :cond_14

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_2b

    :cond_14
    iget-object v0, p0, Lg0/l;->h:Ljava/util/ArrayList;

    if-eqz v0, :cond_1e

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2b

    :cond_1e
    iget-object v0, p0, Lg0/l;->i:Ljava/util/ArrayList;

    if-eqz v0, :cond_31

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2b

    goto/32 :goto_31

    :cond_2b
    invoke-direct {p0, p1, p2}, Lg0/l;->h(Landroid/view/View;Z)V

    goto/32 :goto_af

    :cond_31
    :goto_31
    move v0, v1

    :goto_32
    iget-object v2, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_75

    iget-object v2, p0, Lg0/l;->f:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_70

    new-instance v3, Lg0/r;

    invoke-direct {v3, v2}, Lg0/r;-><init>(Landroid/view/View;)V

    if-eqz p2, :cond_59

    invoke-virtual {p0, v3}, Lg0/l;->k(Lg0/r;)V

    goto/32 :goto_5c

    :cond_59
    invoke-virtual {p0, v3}, Lg0/l;->g(Lg0/r;)V

    :goto_5c
    iget-object v4, v3, Lg0/r;->c:Ljava/util/ArrayList;

    invoke-virtual {v4, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, v3}, Lg0/l;->j(Lg0/r;)V

    if-eqz p2, :cond_6b

    iget-object v4, p0, Lg0/l;->q:Lg0/s;

    goto/32 :goto_6d

    :cond_6b
    iget-object v4, p0, Lg0/l;->r:Lg0/s;

    :goto_6d
    invoke-static {v4, v2, v3}, Lg0/l;->d(Lg0/s;Landroid/view/View;Lg0/r;)V

    :cond_70
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_32

    :cond_75
    move p1, v1

    :goto_76
    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge p1, v0, :cond_af

    iget-object v0, p0, Lg0/l;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    new-instance v2, Lg0/r;

    invoke-direct {v2, v0}, Lg0/r;-><init>(Landroid/view/View;)V

    if-eqz p2, :cond_93

    invoke-virtual {p0, v2}, Lg0/l;->k(Lg0/r;)V

    goto/32 :goto_96

    :cond_93
    invoke-virtual {p0, v2}, Lg0/l;->g(Lg0/r;)V

    :goto_96
    iget-object v3, v2, Lg0/r;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, v2}, Lg0/l;->j(Lg0/r;)V

    if-eqz p2, :cond_a5

    iget-object v3, p0, Lg0/l;->q:Lg0/s;

    goto/32 :goto_a7

    :cond_a5
    iget-object v3, p0, Lg0/l;->r:Lg0/s;

    :goto_a7
    invoke-static {v3, v0, v2}, Lg0/l;->d(Lg0/s;Landroid/view/View;Lg0/r;)V

    add-int/lit8 p1, p1, 0x1

    goto/32 :goto_76

    :cond_af
    :goto_af
    if-nez p2, :cond_f7

    iget-object p1, p0, Lg0/l;->F:Lk/a;

    if-eqz p1, :cond_f7

    invoke-virtual {p1}, Lk/g;->size()I

    move-result p1

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, p1}, Ljava/util/ArrayList;-><init>(I)V

    move v0, v1

    :goto_bf
    if-ge v0, p1, :cond_d9

    iget-object v2, p0, Lg0/l;->F:Lk/a;

    invoke-virtual {v2, v0}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lg0/l;->q:Lg0/s;

    iget-object v3, v3, Lg0/s;->d:Lk/a;

    invoke-virtual {v3, v2}, Lk/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_bf

    :cond_d9
    :goto_d9
    if-ge v1, p1, :cond_f7

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    if-eqz v0, :cond_f2

    iget-object v2, p0, Lg0/l;->F:Lk/a;

    invoke-virtual {v2, v1}, Lk/g;->m(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Lg0/l;->q:Lg0/s;

    iget-object v3, v3, Lg0/s;->d:Lk/a;

    invoke-virtual {v3, v2, v0}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f2
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_d9

    :cond_f7
    return-void
.end method

.method m(Z)V
    .registers 2

    if-eqz p1, :cond_15

    iget-object p1, p0, Lg0/l;->q:Lg0/s;

    iget-object p1, p1, Lg0/s;->a:Lk/a;

    invoke-virtual {p1}, Lk/g;->clear()V

    iget-object p1, p0, Lg0/l;->q:Lg0/s;

    iget-object p1, p1, Lg0/s;->b:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    iget-object p1, p0, Lg0/l;->q:Lg0/s;

    goto/32 :goto_25

    :cond_15
    iget-object p1, p0, Lg0/l;->r:Lg0/s;

    iget-object p1, p1, Lg0/s;->a:Lk/a;

    invoke-virtual {p1}, Lk/g;->clear()V

    iget-object p1, p0, Lg0/l;->r:Lg0/s;

    iget-object p1, p1, Lg0/s;->b:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    iget-object p1, p0, Lg0/l;->r:Lg0/s;

    :goto_25
    iget-object p1, p1, Lg0/s;->c:Lk/d;

    invoke-virtual {p1}, Lk/d;->a()V

    return-void
.end method

.method public n()Lg0/l;
    .registers 4

    const/4 v0, 0x0

    :try_start_1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg0/l;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v1, Lg0/l;->D:Ljava/util/ArrayList;

    new-instance v2, Lg0/s;

    invoke-direct {v2}, Lg0/s;-><init>()V

    iput-object v2, v1, Lg0/l;->q:Lg0/s;

    new-instance v2, Lg0/s;

    invoke-direct {v2}, Lg0/s;-><init>()V

    iput-object v2, v1, Lg0/l;->r:Lg0/s;

    iput-object v0, v1, Lg0/l;->u:Ljava/util/ArrayList;

    iput-object v0, v1, Lg0/l;->v:Ljava/util/ArrayList;
    :try_end_20
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_1 .. :try_end_20} :catch_21

    return-object v1

    :catch_21
    return-object v0
.end method

.method public o(Landroid/view/ViewGroup;Lg0/r;Lg0/r;)Landroid/animation/Animator;
    .registers 4

    const/4 p1, 0x0

    return-object p1
.end method

.method protected p(Landroid/view/ViewGroup;Lg0/s;Lg0/s;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "Lg0/s;",
            "Lg0/s;",
            "Ljava/util/ArrayList<",
            "Lg0/r;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lg0/r;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v6, p0

    invoke-static {}, Lg0/l;->y()Lk/a;

    move-result-object v7

    new-instance v8, Landroid/util/SparseIntArray;

    invoke-direct {v8}, Landroid/util/SparseIntArray;-><init>()V

    invoke-virtual/range {p4 .. p4}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v11, 0x0

    :goto_10
    const-wide v0, 0x7fffffffffffffffL

    if-ge v11, v9, :cond_125

    move-object/from16 v12, p4

    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg0/r;

    move-object/from16 v13, p5

    invoke-virtual {v13, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg0/r;

    if-eqz v0, :cond_32

    iget-object v3, v0, Lg0/r;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_32

    const/4 v0, 0x0

    :cond_32
    if-eqz v1, :cond_3d

    iget-object v3, v1, Lg0/r;->c:Ljava/util/ArrayList;

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3d

    const/4 v1, 0x0

    :cond_3d
    if-nez v0, :cond_4a

    if-nez v1, :cond_4a

    :cond_41
    move-object/from16 v14, p1

    :cond_43
    move-object/from16 v15, p3

    move/from16 v17, v9

    goto/32 :goto_11e

    :cond_4a
    if-eqz v0, :cond_5b

    if-eqz v1, :cond_5b

    invoke-virtual {v6, v0, v1}, Lg0/l;->G(Lg0/r;Lg0/r;)Z

    move-result v3

    if-eqz v3, :cond_57

    goto/32 :goto_5b

    :cond_57
    const/4 v3, 0x0

    goto/32 :goto_5c

    :cond_5b
    :goto_5b
    const/4 v3, 0x1

    :goto_5c
    if-eqz v3, :cond_41

    move-object/from16 v14, p1

    invoke-virtual {v6, v14, v0, v1}, Lg0/l;->o(Landroid/view/ViewGroup;Lg0/r;Lg0/r;)Landroid/animation/Animator;

    move-result-object v3

    if-eqz v3, :cond_43

    if-eqz v1, :cond_f8

    iget-object v0, v1, Lg0/r;->b:Landroid/view/View;

    invoke-virtual/range {p0 .. p0}, Lg0/l;->E()[Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_e9

    array-length v4, v1

    if-lez v4, :cond_e9

    new-instance v4, Lg0/r;

    invoke-direct {v4, v0}, Lg0/r;-><init>(Landroid/view/View;)V

    move-object/from16 v15, p3

    iget-object v5, v15, Lg0/s;->a:Lk/a;

    invoke-virtual {v5, v0}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/r;

    if-eqz v5, :cond_a8

    const/4 v2, 0x0

    :goto_85
    array-length v10, v1

    if-ge v2, v10, :cond_a8

    iget-object v10, v4, Lg0/r;->a:Ljava/util/Map;

    move-object/from16 v16, v3

    aget-object v3, v1, v2

    move/from16 v17, v9

    iget-object v9, v5, Lg0/r;->a:Ljava/util/Map;

    move-object/from16 v18, v5

    aget-object v5, v1, v2

    invoke-interface {v9, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v10, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    move-object/from16 v3, v16

    move/from16 v9, v17

    move-object/from16 v5, v18

    goto/32 :goto_85

    :cond_a8
    move-object/from16 v16, v3

    move/from16 v17, v9

    invoke-virtual {v7}, Lk/g;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_b1
    if-ge v2, v1, :cond_e4

    invoke-virtual {v7, v2}, Lk/g;->i(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/animation/Animator;

    invoke-virtual {v7, v3}, Lk/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg0/l$d;

    iget-object v5, v3, Lg0/l$d;->c:Lg0/r;

    if-eqz v5, :cond_df

    iget-object v5, v3, Lg0/l$d;->a:Landroid/view/View;

    if-ne v5, v0, :cond_df

    iget-object v5, v3, Lg0/l$d;->b:Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, Lg0/l;->v()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_df

    iget-object v3, v3, Lg0/l$d;->c:Lg0/r;

    invoke-virtual {v3, v4}, Lg0/r;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_df

    const/4 v2, 0x0

    goto/32 :goto_f2

    :cond_df
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_b1

    :cond_e4
    move-object/from16 v2, v16

    goto/32 :goto_f2

    :cond_e9
    move-object/from16 v15, p3

    move-object/from16 v16, v3

    move/from16 v17, v9

    move-object/from16 v2, v16

    const/4 v4, 0x0

    :goto_f2
    move-object v1, v0

    move-object v9, v2

    move-object v5, v4

    goto/32 :goto_104

    :cond_f8
    move-object/from16 v15, p3

    move-object/from16 v16, v3

    move/from16 v17, v9

    iget-object v0, v0, Lg0/r;->b:Landroid/view/View;

    move-object v1, v0

    move-object/from16 v9, v16

    const/4 v5, 0x0

    :goto_104
    if-eqz v9, :cond_11e

    new-instance v10, Lg0/l$d;

    invoke-virtual/range {p0 .. p0}, Lg0/l;->v()Ljava/lang/String;

    move-result-object v2

    invoke-static/range {p1 .. p1}, Lg0/y;->d(Landroid/view/View;)Lg0/h0;

    move-result-object v4

    move-object v0, v10

    move-object/from16 v3, p0

    invoke-direct/range {v0 .. v5}, Lg0/l$d;-><init>(Landroid/view/View;Ljava/lang/String;Lg0/l;Lg0/h0;Lg0/r;)V

    invoke-virtual {v7, v9, v10}, Lk/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v6, Lg0/l;->D:Ljava/util/ArrayList;

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_11e
    :goto_11e
    add-int/lit8 v11, v11, 0x1

    move/from16 v9, v17

    goto/32 :goto_10

    :cond_125
    invoke-virtual {v8}, Landroid/util/SparseIntArray;->size()I

    move-result v2

    if-eqz v2, :cond_151

    const/4 v10, 0x0

    :goto_12c
    invoke-virtual {v8}, Landroid/util/SparseIntArray;->size()I

    move-result v2

    if-ge v10, v2, :cond_151

    invoke-virtual {v8, v10}, Landroid/util/SparseIntArray;->keyAt(I)I

    move-result v2

    iget-object v3, v6, Lg0/l;->D:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/animation/Animator;

    invoke-virtual {v8, v10}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v3

    int-to-long v3, v3

    sub-long/2addr v3, v0

    invoke-virtual {v2}, Landroid/animation/Animator;->getStartDelay()J

    move-result-wide v11

    add-long/2addr v3, v11

    invoke-virtual {v2, v3, v4}, Landroid/animation/Animator;->setStartDelay(J)V

    add-int/lit8 v10, v10, 0x1

    goto/32 :goto_12c

    :cond_151
    return-void
.end method

.method protected q()V
    .registers 7

    iget v0, p0, Lg0/l;->z:I

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    iput v0, p0, Lg0/l;->z:I

    if-nez v0, :cond_70

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    const/4 v2, 0x0

    if-eqz v0, :cond_30

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_30

    iget-object v0, p0, Lg0/l;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v2

    :goto_20
    if-ge v4, v3, :cond_30

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/l$f;

    invoke-interface {v5, p0}, Lg0/l$f;->c(Lg0/l;)V

    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_20

    :cond_30
    move v0, v2

    :goto_31
    iget-object v3, p0, Lg0/l;->q:Lg0/s;

    iget-object v3, v3, Lg0/s;->c:Lk/d;

    invoke-virtual {v3}, Lk/d;->m()I

    move-result v3

    if-ge v0, v3, :cond_4f

    iget-object v3, p0, Lg0/l;->q:Lg0/s;

    iget-object v3, v3, Lg0/s;->c:Lk/d;

    invoke-virtual {v3, v0}, Lk/d;->n(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_4a

    invoke-static {v3, v2}, Ly/p;->i0(Landroid/view/View;Z)V

    :cond_4a
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_31

    :cond_4f
    move v0, v2

    :goto_50
    iget-object v3, p0, Lg0/l;->r:Lg0/s;

    iget-object v3, v3, Lg0/s;->c:Lk/d;

    invoke-virtual {v3}, Lk/d;->m()I

    move-result v3

    if-ge v0, v3, :cond_6e

    iget-object v3, p0, Lg0/l;->r:Lg0/s;

    iget-object v3, v3, Lg0/s;->c:Lk/d;

    invoke-virtual {v3, v0}, Lk/d;->n(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    if-eqz v3, :cond_69

    invoke-static {v3, v2}, Ly/p;->i0(Landroid/view/View;Z)V

    :cond_69
    add-int/lit8 v0, v0, 0x1

    goto/32 :goto_50

    :cond_6e
    iput-boolean v1, p0, Lg0/l;->B:Z

    :cond_70
    return-void
.end method

.method public r()J
    .registers 3

    iget-wide v0, p0, Lg0/l;->d:J

    return-wide v0
.end method

.method public s()Lg0/l$e;
    .registers 2

    iget-object v0, p0, Lg0/l;->E:Lg0/l$e;

    return-object v0
.end method

.method public t()Landroid/animation/TimeInterpolator;
    .registers 2

    iget-object v0, p0, Lg0/l;->e:Landroid/animation/TimeInterpolator;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .registers 2

    const-string/jumbo v0, ""

    invoke-virtual {p0, v0}, Lg0/l;->c0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method u(Landroid/view/View;Z)Lg0/r;
    .registers 9

    iget-object v0, p0, Lg0/l;->s:Lg0/p;

    if-eqz v0, :cond_9

    invoke-virtual {v0, p1, p2}, Lg0/l;->u(Landroid/view/View;Z)Lg0/r;

    move-result-object p1

    return-object p1

    :cond_9
    if-eqz p2, :cond_10

    iget-object v0, p0, Lg0/l;->u:Ljava/util/ArrayList;

    goto/32 :goto_12

    :cond_10
    iget-object v0, p0, Lg0/l;->v:Ljava/util/ArrayList;

    :goto_12
    const/4 v1, 0x0

    if-nez v0, :cond_16

    return-object v1

    :cond_16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, -0x1

    const/4 v4, 0x0

    :goto_1c
    if-ge v4, v2, :cond_34

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg0/r;

    if-nez v5, :cond_27

    return-object v1

    :cond_27
    iget-object v5, v5, Lg0/r;->b:Landroid/view/View;

    if-ne v5, p1, :cond_2f

    move v3, v4

    goto/32 :goto_34

    :cond_2f
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_1c

    :cond_34
    :goto_34
    if-ltz v3, :cond_46

    if-eqz p2, :cond_3d

    iget-object p1, p0, Lg0/l;->v:Ljava/util/ArrayList;

    goto/32 :goto_3f

    :cond_3d
    iget-object p1, p0, Lg0/l;->u:Ljava/util/ArrayList;

    :goto_3f
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    move-object v1, p1

    check-cast v1, Lg0/r;

    :cond_46
    return-object v1
.end method

.method public v()Ljava/lang/String;
    .registers 2

    iget-object v0, p0, Lg0/l;->b:Ljava/lang/String;

    return-object v0
.end method

.method public w()Lg0/g;
    .registers 2

    iget-object v0, p0, Lg0/l;->G:Lg0/g;

    return-object v0
.end method

.method public x()Lg0/o;
    .registers 2

    const/4 v0, 0x0

    return-object v0
.end method

.method public z()J
    .registers 3

    iget-wide v0, p0, Lg0/l;->c:J

    return-wide v0
.end method
