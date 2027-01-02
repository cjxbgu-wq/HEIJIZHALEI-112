.class public abstract Lp3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Z

.field private c:Lp3/c;

.field private d:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .registers 4

    const-string/jumbo v0, "name"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp3/a;->a:Ljava/lang/String;

    iput-boolean p2, p0, Lp3/a;->b:Z

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lp3/a;->d:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ZILe3/d;)V
    .registers 5

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_5

    const/4 p2, 0x1

    :cond_5
    invoke-direct {p0, p1, p2}, Lp3/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public final a()Z
    .registers 2

    iget-boolean v0, p0, Lp3/a;->b:Z

    return v0
.end method

.method public final b()Ljava/lang/String;
    .registers 2

    iget-object v0, p0, Lp3/a;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final c()J
    .registers 3

    iget-wide v0, p0, Lp3/a;->d:J

    return-wide v0
.end method

.method public final d()Lp3/c;
    .registers 2

    iget-object v0, p0, Lp3/a;->c:Lp3/c;

    return-object v0
.end method

.method public final e(Lp3/c;)V
    .registers 3

    const-string/jumbo v0, "queue"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lp3/a;->c:Lp3/c;

    if-ne v0, p1, :cond_b

    return-void

    :cond_b
    if-nez v0, :cond_11

    const/4 v0, 0x1

    goto/32 :goto_12

    :cond_11
    const/4 v0, 0x0

    :goto_12
    if-eqz v0, :cond_17

    iput-object p1, p0, Lp3/a;->c:Lp3/c;

    return-void

    :cond_17
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string/jumbo v0, "task is in multiple queues"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public abstract f()J
.end method

.method public final g(J)V
    .registers 3

    iput-wide p1, p0, Lp3/a;->d:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .registers 2

    iget-object v0, p0, Lp3/a;->a:Ljava/lang/String;

    return-object v0
.end method
