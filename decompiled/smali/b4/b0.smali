.class public final Lb4/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb4/b0$a;
    }
.end annotation


# static fields
.field public static final h:Lb4/b0$a;


# instance fields
.field public final a:[B

.field public b:I

.field public c:I

.field public d:Z

.field public e:Z

.field public f:Lb4/b0;

.field public g:Lb4/b0;


# direct methods
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lb4/b0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lb4/b0$a;-><init>(Le3/d;)V

    sput-object v0, Lb4/b0;->h:Lb4/b0$a;

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2000

    new-array v0, v0, [B

    iput-object v0, p0, Lb4/b0;->a:[B

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb4/b0;->e:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lb4/b0;->d:Z

    return-void
.end method

.method public constructor <init>([BIIZZ)V
    .registers 7

    const-string/jumbo v0, "data"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb4/b0;->a:[B

    iput p2, p0, Lb4/b0;->b:I

    iput p3, p0, Lb4/b0;->c:I

    iput-boolean p4, p0, Lb4/b0;->d:Z

    iput-boolean p5, p0, Lb4/b0;->e:Z

    return-void
.end method


# virtual methods
.method public final a()V
    .registers 5

    iget-object v0, p0, Lb4/b0;->g:Lb4/b0;

    const/4 v1, 0x0

    if-eq v0, p0, :cond_9

    const/4 v2, 0x1

    goto/32 :goto_a

    :cond_9
    move v2, v1

    :goto_a
    if-eqz v2, :cond_48

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    iget-boolean v0, v0, Lb4/b0;->e:Z

    if-nez v0, :cond_14

    return-void

    :cond_14
    iget v0, p0, Lb4/b0;->c:I

    iget v2, p0, Lb4/b0;->b:I

    sub-int/2addr v0, v2

    iget-object v2, p0, Lb4/b0;->g:Lb4/b0;

    invoke-static {v2}, Le3/f;->b(Ljava/lang/Object;)V

    iget v2, v2, Lb4/b0;->c:I

    rsub-int v2, v2, 0x2000

    iget-object v3, p0, Lb4/b0;->g:Lb4/b0;

    invoke-static {v3}, Le3/f;->b(Ljava/lang/Object;)V

    iget-boolean v3, v3, Lb4/b0;->d:Z

    if-eqz v3, :cond_2e

    goto/32 :goto_35

    :cond_2e
    iget-object v1, p0, Lb4/b0;->g:Lb4/b0;

    invoke-static {v1}, Le3/f;->b(Ljava/lang/Object;)V

    iget v1, v1, Lb4/b0;->b:I

    :goto_35
    add-int/2addr v2, v1

    if-le v0, v2, :cond_39

    return-void

    :cond_39
    iget-object v1, p0, Lb4/b0;->g:Lb4/b0;

    invoke-static {v1}, Le3/f;->b(Ljava/lang/Object;)V

    invoke-virtual {p0, v1, v0}, Lb4/b0;->f(Lb4/b0;I)V

    invoke-virtual {p0}, Lb4/b0;->b()Lb4/b0;

    invoke-static {p0}, Lb4/c0;->b(Lb4/b0;)V

    return-void

    :cond_48
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string/jumbo v1, "cannot compact"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final b()Lb4/b0;
    .registers 5

    iget-object v0, p0, Lb4/b0;->f:Lb4/b0;

    const/4 v1, 0x0

    if-eq v0, p0, :cond_8

    goto/32 :goto_9

    :cond_8
    move-object v0, v1

    :goto_9
    iget-object v2, p0, Lb4/b0;->g:Lb4/b0;

    invoke-static {v2}, Le3/f;->b(Ljava/lang/Object;)V

    iget-object v3, p0, Lb4/b0;->f:Lb4/b0;

    iput-object v3, v2, Lb4/b0;->f:Lb4/b0;

    iget-object v2, p0, Lb4/b0;->f:Lb4/b0;

    invoke-static {v2}, Le3/f;->b(Ljava/lang/Object;)V

    iget-object v3, p0, Lb4/b0;->g:Lb4/b0;

    iput-object v3, v2, Lb4/b0;->g:Lb4/b0;

    iput-object v1, p0, Lb4/b0;->f:Lb4/b0;

    iput-object v1, p0, Lb4/b0;->g:Lb4/b0;

    return-object v0
.end method

.method public final c(Lb4/b0;)Lb4/b0;
    .registers 3

    const-string/jumbo v0, "segment"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p0, p1, Lb4/b0;->g:Lb4/b0;

    iget-object v0, p0, Lb4/b0;->f:Lb4/b0;

    iput-object v0, p1, Lb4/b0;->f:Lb4/b0;

    iget-object v0, p0, Lb4/b0;->f:Lb4/b0;

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    iput-object p1, v0, Lb4/b0;->g:Lb4/b0;

    iput-object p1, p0, Lb4/b0;->f:Lb4/b0;

    return-object p1
.end method

.method public final d()Lb4/b0;
    .registers 8

    const/4 v0, 0x1

    iput-boolean v0, p0, Lb4/b0;->d:Z

    new-instance v0, Lb4/b0;

    iget-object v2, p0, Lb4/b0;->a:[B

    iget v3, p0, Lb4/b0;->b:I

    iget v4, p0, Lb4/b0;->c:I

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v1, v0

    invoke-direct/range {v1 .. v6}, Lb4/b0;-><init>([BIIZZ)V

    return-object v0
.end method

.method public final e(I)Lb4/b0;
    .registers 10

    if-lez p1, :cond_d

    iget v0, p0, Lb4/b0;->c:I

    iget v1, p0, Lb4/b0;->b:I

    sub-int/2addr v0, v1

    if-gt p1, v0, :cond_d

    const/4 v0, 0x1

    goto/32 :goto_e

    :cond_d
    const/4 v0, 0x0

    :goto_e
    if-eqz v0, :cond_40

    const/16 v0, 0x400

    if-lt p1, v0, :cond_1b

    invoke-virtual {p0}, Lb4/b0;->d()Lb4/b0;

    move-result-object v0

    goto/32 :goto_2d

    :cond_1b
    invoke-static {}, Lb4/c0;->c()Lb4/b0;

    move-result-object v0

    iget-object v1, p0, Lb4/b0;->a:[B

    iget-object v2, v0, Lb4/b0;->a:[B

    const/4 v3, 0x0

    iget v4, p0, Lb4/b0;->b:I

    add-int v5, v4, p1

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Lv2/f;->f([B[BIIIILjava/lang/Object;)[B

    :goto_2d
    iget v1, v0, Lb4/b0;->b:I

    add-int/2addr v1, p1

    iput v1, v0, Lb4/b0;->c:I

    iget v1, p0, Lb4/b0;->b:I

    add-int/2addr v1, p1

    iput v1, p0, Lb4/b0;->b:I

    iget-object p1, p0, Lb4/b0;->g:Lb4/b0;

    invoke-static {p1}, Le3/f;->b(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lb4/b0;->c(Lb4/b0;)Lb4/b0;

    return-object v0

    :cond_40
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string/jumbo v0, "byteCount out of range"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final f(Lb4/b0;I)V
    .registers 11

    const-string/jumbo v0, "sink"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p1, Lb4/b0;->e:Z

    if-eqz v0, :cond_57

    iget v5, p1, Lb4/b0;->c:I

    add-int v0, v5, p2

    const/16 v1, 0x2000

    if-le v0, v1, :cond_3f

    iget-boolean v0, p1, Lb4/b0;->d:Z

    if-nez v0, :cond_39

    add-int v0, v5, p2

    iget v4, p1, Lb4/b0;->b:I

    sub-int/2addr v0, v4

    if-gt v0, v1, :cond_33

    iget-object v2, p1, Lb4/b0;->a:[B

    const/4 v3, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    move-object v1, v2

    invoke-static/range {v1 .. v7}, Lv2/f;->f([B[BIIIILjava/lang/Object;)[B

    iget v0, p1, Lb4/b0;->c:I

    iget v1, p1, Lb4/b0;->b:I

    sub-int/2addr v0, v1

    iput v0, p1, Lb4/b0;->c:I

    const/4 v0, 0x0

    iput v0, p1, Lb4/b0;->b:I

    goto/32 :goto_3f

    :cond_33
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_39
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :cond_3f
    :goto_3f
    iget-object v0, p0, Lb4/b0;->a:[B

    iget-object v1, p1, Lb4/b0;->a:[B

    iget v2, p1, Lb4/b0;->c:I

    iget v3, p0, Lb4/b0;->b:I

    add-int v4, v3, p2

    invoke-static {v0, v1, v2, v3, v4}, Lv2/f;->d([B[BIII)[B

    iget v0, p1, Lb4/b0;->c:I

    add-int/2addr v0, p2

    iput v0, p1, Lb4/b0;->c:I

    iget p1, p0, Lb4/b0;->b:I

    add-int/2addr p1, p2

    iput p1, p0, Lb4/b0;->b:I

    return-void

    :cond_57
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "only owner can write"

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
