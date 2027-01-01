.class public final Lg3/b;
.super Lv2/l;
.source "SourceFile"


# instance fields
.field private final b:I

.field private final c:I

.field private d:Z

.field private e:I


# direct methods
.method public constructor <init>(CCI)V
    .registers 6

    invoke-direct {p0}, Lv2/l;-><init>()V

    iput p3, p0, Lg3/b;->b:I

    iput p2, p0, Lg3/b;->c:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-lez p3, :cond_14

    invoke-static {p1, p2}, Le3/f;->f(II)I

    move-result p3

    if-gtz p3, :cond_1d

    goto/32 :goto_1e

    :cond_14
    invoke-static {p1, p2}, Le3/f;->f(II)I

    move-result p3

    if-ltz p3, :cond_1d

    goto/32 :goto_1e

    :cond_1d
    move v0, v1

    :goto_1e
    iput-boolean v0, p0, Lg3/b;->d:Z

    if-eqz v0, :cond_25

    goto/32 :goto_26

    :cond_25
    move p1, p2

    :goto_26
    iput p1, p0, Lg3/b;->e:I

    return-void
.end method


# virtual methods
.method public a()C
    .registers 3

    iget v0, p0, Lg3/b;->e:I

    iget v1, p0, Lg3/b;->c:I

    if-ne v0, v1, :cond_16

    iget-boolean v1, p0, Lg3/b;->d:Z

    if-eqz v1, :cond_10

    const/4 v1, 0x0

    iput-boolean v1, p0, Lg3/b;->d:Z

    goto/32 :goto_1b

    :cond_10
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_16
    iget v1, p0, Lg3/b;->b:I

    add-int/2addr v1, v0

    iput v1, p0, Lg3/b;->e:I

    :goto_1b
    int-to-char v0, v0

    return v0
.end method

.method public hasNext()Z
    .registers 2

    iget-boolean v0, p0, Lg3/b;->d:Z

    return v0
.end method
