.class public final Lg3/e;
.super Lv2/b0;
.source "SourceFile"


# instance fields
.field private final b:I

.field private final c:I

.field private d:Z

.field private e:I


# direct methods
.method public constructor <init>(III)V
    .registers 6

    invoke-direct {p0}, Lv2/b0;-><init>()V

    iput p3, p0, Lg3/e;->b:I

    iput p2, p0, Lg3/e;->c:I

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-lez p3, :cond_10

    if-gt p1, p2, :cond_15

    goto/32 :goto_16

    :cond_10
    if-lt p1, p2, :cond_15

    goto/32 :goto_16

    :cond_15
    move v0, v1

    :goto_16
    iput-boolean v0, p0, Lg3/e;->d:Z

    if-eqz v0, :cond_1d

    goto/32 :goto_1e

    :cond_1d
    move p1, p2

    :goto_1e
    iput p1, p0, Lg3/e;->e:I

    return-void
.end method


# virtual methods
.method public a()I
    .registers 3

    iget v0, p0, Lg3/e;->e:I

    iget v1, p0, Lg3/e;->c:I

    if-ne v0, v1, :cond_16

    iget-boolean v1, p0, Lg3/e;->d:Z

    if-eqz v1, :cond_10

    const/4 v1, 0x0

    iput-boolean v1, p0, Lg3/e;->d:Z

    goto/32 :goto_1b

    :cond_10
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_16
    iget v1, p0, Lg3/e;->b:I

    add-int/2addr v1, v0

    iput v1, p0, Lg3/e;->e:I

    :goto_1b
    return v0
.end method

.method public hasNext()Z
    .registers 2

    iget-boolean v0, p0, Lg3/e;->d:Z

    return v0
.end method
