.class public final Lq3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll3/e;
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq3/h$a;,
        Lq3/h$b;
    }
.end annotation


# instance fields
.field private final b:Ll3/y;

.field private final c:Ll3/a0;

.field private final d:Z

.field private final e:Lq3/j;

.field private final f:Ll3/s;

.field private final g:Lq3/h$c;

.field private final h:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private i:Ljava/lang/Object;

.field private j:Lq3/d;

.field private k:Lq3/i;

.field private l:Z

.field private m:Lq3/c;

.field private n:Z

.field private o:Z

.field private p:Z

.field private volatile q:Z

.field private volatile r:Lq3/c;

.field private final s:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lq3/n$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ll3/y;Ll3/a0;Z)V
    .registers 6

    const-string/jumbo v0, "client"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "originalRequest"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq3/h;->b:Ll3/y;

    iput-object p2, p0, Lq3/h;->c:Ll3/a0;

    iput-boolean p3, p0, Lq3/h;->d:Z

    invoke-virtual {p1}, Ll3/y;->h()Ll3/l;

    move-result-object p2

    invoke-virtual {p2}, Ll3/l;->b()Lq3/j;

    move-result-object p2

    iput-object p2, p0, Lq3/h;->e:Lq3/j;

    invoke-virtual {p1}, Ll3/y;->m()Ll3/s$c;

    move-result-object p2

    invoke-interface {p2, p0}, Ll3/s$c;->a(Ll3/e;)Ll3/s;

    move-result-object p2

    iput-object p2, p0, Lq3/h;->f:Ll3/s;

    new-instance p2, Lq3/h$c;

    invoke-direct {p2, p0}, Lq3/h$c;-><init>(Lq3/h;)V

    invoke-virtual {p1}, Ll3/y;->e()I

    move-result p1

    int-to-long v0, p1

    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p2, v0, v1, p1}, Lb4/h0;->g(JLjava/util/concurrent/TimeUnit;)Lb4/h0;

    iput-object p2, p0, Lq3/h;->g:Lq3/h$c;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object p1, p0, Lq3/h;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lq3/h;->p:Z

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, Lq3/h;->s:Ljava/util/concurrent/CopyOnWriteArrayList;

    return-void
.end method

.method private final B(Ljava/io/IOException;)Ljava/io/IOException;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(TE;)TE;"
        }
    .end annotation

    iget-boolean v0, p0, Lq3/h;->l:Z

    if-eqz v0, :cond_5

    return-object p1

    :cond_5
    iget-object v0, p0, Lq3/h;->g:Lq3/h$c;

    invoke-virtual {v0}, Lb4/c;->w()Z

    move-result v0

    if-nez v0, :cond_e

    return-object p1

    :cond_e
    new-instance v0, Ljava/io/InterruptedIOException;

    const-string/jumbo v1, "timeout"

    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    if-eqz p1, :cond_1b

    invoke-virtual {v0, p1}, Ljava/io/InterruptedIOException;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    :cond_1b
    return-object v0
.end method

.method private final C()Ljava/lang/String;
    .registers 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lq3/h;->u()Z

    move-result v1

    if-eqz v1, :cond_11

    const-string/jumbo v1, "canceled "

    goto/32 :goto_14

    :cond_11
    const-string/jumbo v1, ""

    :goto_14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lq3/h;->d:Z

    if-eqz v1, :cond_21

    const-string/jumbo v1, "web socket"

    goto/32 :goto_24

    :cond_21
    const-string/jumbo v1, "call"

    :goto_24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, " to "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lq3/h;->x()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic a(Lq3/h;)Lq3/h$c;
    .registers 1

    iget-object p0, p0, Lq3/h;->g:Lq3/h$c;

    return-object p0
.end method

.method public static final synthetic b(Lq3/h;)Ljava/lang/String;
    .registers 1

    invoke-direct {p0}, Lq3/h;->C()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final d(Ljava/io/IOException;)Ljava/io/IOException;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(TE;)TE;"
        }
    .end annotation

    sget-boolean v0, Lm3/s;->e:Z

    if-eqz v0, :cond_36

    invoke-static {p0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    goto/32 :goto_36

    :cond_d
    new-instance p1, Ljava/lang/AssertionError;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "Thread "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, " MUST NOT hold lock on "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    :cond_36
    :goto_36
    iget-object v1, p0, Lq3/h;->k:Lq3/i;

    if-eqz v1, :cond_b0

    if-eqz v0, :cond_6e

    invoke-static {v1}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_45

    goto/32 :goto_6e

    :cond_45
    new-instance p1, Ljava/lang/AssertionError;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "Thread "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, " MUST NOT hold lock on "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    :cond_6e
    :goto_6e
    monitor-enter v1

    :try_start_6f
    invoke-virtual {p0}, Lq3/h;->y()Ljava/net/Socket;

    move-result-object v0
    :try_end_73
    .catchall {:try_start_6f .. :try_end_73} :catchall_ad

    monitor-exit v1

    iget-object v2, p0, Lq3/h;->k:Lq3/i;

    if-nez v2, :cond_95

    if-eqz v0, :cond_7d

    invoke-static {v0}, Lm3/s;->f(Ljava/net/Socket;)V

    :cond_7d
    iget-object v2, p0, Lq3/h;->f:Ll3/s;

    invoke-virtual {v2, p0, v1}, Ll3/s;->k(Ll3/e;Ll3/j;)V

    invoke-virtual {v1}, Lq3/i;->i()Ll3/k;

    move-result-object v2

    invoke-virtual {v2, v1, p0}, Ll3/k;->g(Ll3/j;Ll3/e;)V

    if-eqz v0, :cond_b0

    invoke-virtual {v1}, Lq3/i;->i()Ll3/k;

    move-result-object v0

    invoke-virtual {v0, v1}, Ll3/k;->f(Ll3/j;)V

    goto/32 :goto_b0

    :cond_95
    if-nez v0, :cond_9b

    const/4 v0, 0x1

    goto/32 :goto_9c

    :cond_9b
    const/4 v0, 0x0

    :goto_9c
    if-eqz v0, :cond_a1

    goto/32 :goto_b0

    :cond_a1
    const-string p1, "Check failed."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_ad
    move-exception p1

    monitor-exit v1

    throw p1

    :cond_b0
    :goto_b0
    invoke-direct {p0, p1}, Lq3/h;->B(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object v0

    if-eqz p1, :cond_c1

    iget-object p1, p0, Lq3/h;->f:Ll3/s;

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    invoke-virtual {p1, p0, v0}, Ll3/s;->d(Ll3/e;Ljava/io/IOException;)V

    goto/32 :goto_c6

    :cond_c1
    iget-object p1, p0, Lq3/h;->f:Ll3/s;

    invoke-virtual {p1, p0}, Ll3/s;->c(Ll3/e;)V

    :goto_c6
    return-object v0
.end method

.method private final e()V
    .registers 3

    sget-object v0, Lw3/h;->a:Lw3/h$a;

    invoke-virtual {v0}, Lw3/h$a;->g()Lw3/h;

    move-result-object v0

    const-string/jumbo v1, "response.body().close()"

    invoke-virtual {v0, v1}, Lw3/h;->h(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lq3/h;->i:Ljava/lang/Object;

    iget-object v0, p0, Lq3/h;->f:Ll3/s;

    invoke-virtual {v0, p0}, Ll3/s;->e(Ll3/e;)V

    return-void
.end method

.method private final h(Ll3/v;)Ll3/a;
    .registers 19

    move-object/from16 v0, p0

    invoke-virtual/range {p1 .. p1}, Ll3/v;->k()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_21

    iget-object v1, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v1}, Ll3/y;->E()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v2

    iget-object v1, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v1}, Ll3/y;->s()Ljavax/net/ssl/HostnameVerifier;

    move-result-object v1

    iget-object v3, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v3}, Ll3/y;->f()Ll3/g;

    move-result-object v3

    move-object v10, v1

    move-object v9, v2

    move-object v11, v3

    goto/32 :goto_24

    :cond_21
    move-object v9, v2

    move-object v10, v9

    move-object v11, v10

    :goto_24
    new-instance v1, Ll3/a;

    invoke-virtual/range {p1 .. p1}, Ll3/v;->j()Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {p1 .. p1}, Ll3/v;->o()I

    move-result v6

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->l()Ll3/r;

    move-result-object v7

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->D()Ljavax/net/SocketFactory;

    move-result-object v8

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->z()Ll3/b;

    move-result-object v12

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->y()Ljava/net/Proxy;

    move-result-object v13

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->x()Ljava/util/List;

    move-result-object v14

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->i()Ljava/util/List;

    move-result-object v15

    iget-object v2, v0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2}, Ll3/y;->A()Ljava/net/ProxySelector;

    move-result-object v16

    move-object v4, v1

    invoke-direct/range {v4 .. v16}, Ll3/a;-><init>(Ljava/lang/String;ILl3/r;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Ll3/g;Ll3/b;Ljava/net/Proxy;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V

    return-object v1
.end method


# virtual methods
.method public final A()V
    .registers 3

    iget-boolean v0, p0, Lq3/h;->l:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_e

    iput-boolean v1, p0, Lq3/h;->l:Z

    iget-object v0, p0, Lq3/h;->g:Lq3/h$c;

    invoke-virtual {v0}, Lb4/c;->w()Z

    return-void

    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string/jumbo v1, "Check failed."

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final c(Lq3/i;)V
    .registers 5

    const-string/jumbo v0, "connection"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-boolean v0, Lm3/s;->e:Z

    if-eqz v0, :cond_3c

    invoke-static {p1}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    goto/32 :goto_3c

    :cond_13
    new-instance v0, Ljava/lang/AssertionError;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "Thread "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, " MUST hold lock on "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_3c
    :goto_3c
    iget-object v0, p0, Lq3/h;->k:Lq3/i;

    if-nez v0, :cond_44

    const/4 v0, 0x1

    goto/32 :goto_45

    :cond_44
    const/4 v0, 0x0

    :goto_45
    if-eqz v0, :cond_58

    iput-object p1, p0, Lq3/h;->k:Lq3/i;

    invoke-virtual {p1}, Lq3/i;->f()Ljava/util/List;

    move-result-object p1

    new-instance v0, Lq3/h$b;

    iget-object v1, p0, Lq3/h;->i:Ljava/lang/Object;

    invoke-direct {v0, p0, v1}, Lq3/h$b;-><init>(Lq3/h;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void

    :cond_58
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string/jumbo v0, "Check failed."

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .registers 2

    invoke-virtual {p0}, Lq3/h;->g()Ll3/e;

    move-result-object v0

    return-object v0
.end method

.method public f()V
    .registers 3

    iget-boolean v0, p0, Lq3/h;->q:Z

    if-eqz v0, :cond_5

    return-void

    :cond_5
    const/4 v0, 0x1

    iput-boolean v0, p0, Lq3/h;->q:Z

    iget-object v0, p0, Lq3/h;->r:Lq3/c;

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Lq3/c;->b()V

    :cond_f
    iget-object v0, p0, Lq3/h;->s:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_27

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq3/n$b;

    invoke-interface {v1}, Lq3/n$b;->cancel()V

    goto/32 :goto_15

    :cond_27
    iget-object v0, p0, Lq3/h;->f:Ll3/s;

    invoke-virtual {v0, p0}, Ll3/s;->f(Ll3/e;)V

    return-void
.end method

.method public g()Ll3/e;
    .registers 5

    new-instance v0, Lq3/h;

    iget-object v1, p0, Lq3/h;->b:Ll3/y;

    iget-object v2, p0, Lq3/h;->c:Ll3/a0;

    iget-boolean v3, p0, Lq3/h;->d:Z

    invoke-direct {v0, v1, v2, v3}, Lq3/h;-><init>(Ll3/y;Ll3/a0;Z)V

    return-object v0
.end method

.method public i(Ll3/f;)V
    .registers 5

    const-string/jumbo v0, "responseCallback"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lq3/h;->h:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-direct {p0}, Lq3/h;->e()V

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v0}, Ll3/y;->k()Ll3/q;

    move-result-object v0

    new-instance v1, Lq3/h$a;

    invoke-direct {v1, p0, p1}, Lq3/h$a;-><init>(Lq3/h;Ll3/f;)V

    invoke-virtual {v0, v1}, Ll3/q;->a(Lq3/h$a;)V

    return-void

    :cond_22
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string/jumbo v0, "Already Executed"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final j(Ll3/a0;ZLr3/g;)V
    .registers 11

    const-string/jumbo v0, "request"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "chain"

    invoke-static {p3, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lq3/h;->m:Lq3/c;

    const/4 v1, 0x1

    if-nez v0, :cond_15

    move v0, v1

    goto/32 :goto_16

    :cond_15
    const/4 v0, 0x0

    :goto_16
    if-eqz v0, :cond_79

    monitor-enter p0

    :try_start_19
    iget-boolean v0, p0, Lq3/h;->o:Z

    xor-int/2addr v0, v1

    if-eqz v0, :cond_6a

    iget-boolean v0, p0, Lq3/h;->n:Z

    xor-int/2addr v0, v1

    if-eqz v0, :cond_5e

    sget-object v0, Lu2/l;->a:Lu2/l;
    :try_end_25
    .catchall {:try_start_19 .. :try_end_25} :catchall_76

    monitor-exit p0

    if-eqz p2, :cond_5d

    new-instance p2, Lq3/k;

    iget-object v2, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {p1}, Ll3/a0;->i()Ll3/v;

    move-result-object p1

    invoke-direct {p0, p1}, Lq3/h;->h(Ll3/v;)Ll3/a;

    move-result-object v3

    iget-object p1, p0, Lq3/h;->e:Lq3/j;

    invoke-virtual {p1}, Lq3/j;->d()Ll3/k;

    move-result-object v6

    move-object v1, p2

    move-object v4, p0

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, Lq3/k;-><init>(Ll3/y;Ll3/a;Lq3/h;Lr3/g;Ll3/k;)V

    iget-object p1, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {p1}, Ll3/y;->n()Z

    move-result p1

    if-eqz p1, :cond_56

    new-instance p1, Lq3/f;

    iget-object p3, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {p3}, Ll3/y;->r()Lp3/d;

    move-result-object p3

    invoke-direct {p1, p2, p3}, Lq3/f;-><init>(Lq3/n;Lp3/d;)V

    goto/32 :goto_5b

    :cond_56
    new-instance p1, Lq3/p;

    invoke-direct {p1, p2}, Lq3/p;-><init>(Lq3/n;)V

    :goto_5b
    iput-object p1, p0, Lq3/h;->j:Lq3/d;

    :cond_5d
    return-void

    :cond_5e
    :try_start_5e
    const-string p1, "Check failed."

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_6a
    const-string p1, "cannot make a new request because the previous response is still open: please call response.close()"

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_76
    .catchall {:try_start_5e .. :try_end_76} :catchall_76

    :catchall_76
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_79
    const-string p1, "Check failed."

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final k(Z)V
    .registers 3

    monitor-enter p0

    :try_start_1
    iget-boolean v0, p0, Lq3/h;->p:Z

    if-eqz v0, :cond_15

    sget-object v0, Lu2/l;->a:Lu2/l;
    :try_end_7
    .catchall {:try_start_1 .. :try_end_7} :catchall_21

    monitor-exit p0

    if-eqz p1, :cond_11

    iget-object p1, p0, Lq3/h;->r:Lq3/c;

    if-eqz p1, :cond_11

    invoke-virtual {p1}, Lq3/c;->d()V

    :cond_11
    const/4 p1, 0x0

    iput-object p1, p0, Lq3/h;->m:Lq3/c;

    return-void

    :cond_15
    :try_start_15
    const-string p1, "released"

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_21
    .catchall {:try_start_15 .. :try_end_21} :catchall_21

    :catchall_21
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final l()Ll3/y;
    .registers 2

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    return-object v0
.end method

.method public final m()Lq3/i;
    .registers 2

    iget-object v0, p0, Lq3/h;->k:Lq3/i;

    return-object v0
.end method

.method public final n()Ll3/s;
    .registers 2

    iget-object v0, p0, Lq3/h;->f:Ll3/s;

    return-object v0
.end method

.method public final o()Z
    .registers 2

    iget-boolean v0, p0, Lq3/h;->d:Z

    return v0
.end method

.method public final p()Lq3/c;
    .registers 2

    iget-object v0, p0, Lq3/h;->m:Lq3/c;

    return-object v0
.end method

.method public final q()Ll3/a0;
    .registers 2

    iget-object v0, p0, Lq3/h;->c:Ll3/a0;

    return-object v0
.end method

.method public final r()Ljava/util/concurrent/CopyOnWriteArrayList;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lq3/n$b;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lq3/h;->s:Ljava/util/concurrent/CopyOnWriteArrayList;

    return-object v0
.end method

.method public final s()Ll3/c0;
    .registers 13

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v0}, Ll3/y;->t()Ljava/util/List;

    move-result-object v0

    invoke-static {v2, v0}, Lv2/m;->u(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    new-instance v0, Lr3/j;

    iget-object v1, p0, Lq3/h;->b:Ll3/y;

    invoke-direct {v0, v1}, Lr3/j;-><init>(Ll3/y;)V

    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    new-instance v0, Lr3/a;

    iget-object v1, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v1}, Ll3/y;->j()Ll3/o;

    move-result-object v1

    invoke-direct {v0, v1}, Lr3/a;-><init>(Ll3/o;)V

    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    new-instance v0, Lo3/a;

    iget-object v1, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v1}, Ll3/y;->d()Ll3/c;

    const/4 v9, 0x0

    invoke-direct {v0, v9}, Lo3/a;-><init>(Ll3/c;)V

    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    sget-object v0, Lq3/a;->a:Lq3/a;

    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p0, Lq3/h;->d:Z

    if-nez v0, :cond_46

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v0}, Ll3/y;->u()Ljava/util/List;

    move-result-object v0

    invoke-static {v2, v0}, Lv2/m;->u(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    :cond_46
    new-instance v0, Lr3/b;

    iget-boolean v1, p0, Lq3/h;->d:Z

    invoke-direct {v0, v1}, Lr3/b;-><init>(Z)V

    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    new-instance v10, Lr3/g;

    const/4 v3, 0x0

    const/4 v4, 0x0

    iget-object v5, p0, Lq3/h;->c:Ll3/a0;

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v0}, Ll3/y;->g()I

    move-result v6

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v0}, Ll3/y;->B()I

    move-result v7

    iget-object v0, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v0}, Ll3/y;->G()I

    move-result v8

    move-object v0, v10

    move-object v1, p0

    invoke-direct/range {v0 .. v8}, Lr3/g;-><init>(Lq3/h;Ljava/util/List;ILq3/c;Ll3/a0;III)V

    const/4 v0, 0x0

    :try_start_6e
    iget-object v1, p0, Lq3/h;->c:Ll3/a0;

    invoke-virtual {v10, v1}, Lr3/g;->a(Ll3/a0;)Ll3/c0;

    move-result-object v1

    invoke-virtual {p0}, Lq3/h;->u()Z

    move-result v2
    :try_end_78
    .catch Ljava/io/IOException; {:try_start_6e .. :try_end_78} :catch_8e
    .catchall {:try_start_6e .. :try_end_78} :catchall_8a

    if-nez v2, :cond_7e

    invoke-virtual {p0, v9}, Lq3/h;->w(Ljava/io/IOException;)Ljava/io/IOException;

    return-object v1

    :cond_7e
    :try_start_7e
    invoke-static {v1}, Lm3/p;->f(Ljava/io/Closeable;)V

    new-instance v1, Ljava/io/IOException;

    const-string/jumbo v2, "Canceled"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_8a
    .catch Ljava/io/IOException; {:try_start_7e .. :try_end_8a} :catch_8e
    .catchall {:try_start_7e .. :try_end_8a} :catchall_8a

    :catchall_8a
    move-exception v1

    goto/32 :goto_9f

    :catch_8e
    move-exception v0

    const/4 v1, 0x1

    :try_start_90
    invoke-virtual {p0, v0}, Lq3/h;->w(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object v0

    const-string/jumbo v2, "null cannot be cast to non-null type kotlin.Throwable"

    invoke-static {v0, v2}, Le3/f;->c(Ljava/lang/Object;Ljava/lang/String;)V

    throw v0
    :try_end_9b
    .catchall {:try_start_90 .. :try_end_9b} :catchall_9b

    :catchall_9b
    move-exception v0

    move v11, v1

    move-object v1, v0

    move v0, v11

    :goto_9f
    if-nez v0, :cond_a4

    invoke-virtual {p0, v9}, Lq3/h;->w(Ljava/io/IOException;)Ljava/io/IOException;

    :cond_a4
    throw v1
.end method

.method public final t(Lr3/g;)Lq3/c;
    .registers 6

    const-string/jumbo v0, "chain"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    monitor-enter p0

    :try_start_7
    iget-boolean v0, p0, Lq3/h;->p:Z

    if-eqz v0, :cond_62

    iget-boolean v0, p0, Lq3/h;->o:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    if-eqz v0, :cond_56

    iget-boolean v0, p0, Lq3/h;->n:Z

    xor-int/2addr v0, v1

    if-eqz v0, :cond_4a

    sget-object v0, Lu2/l;->a:Lu2/l;
    :try_end_18
    .catchall {:try_start_7 .. :try_end_18} :catchall_6e

    monitor-exit p0

    iget-object v0, p0, Lq3/h;->j:Lq3/d;

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    invoke-interface {v0}, Lq3/d;->a()Lq3/i;

    move-result-object v2

    iget-object v3, p0, Lq3/h;->b:Ll3/y;

    invoke-virtual {v2, v3, p1}, Lq3/i;->r(Ll3/y;Lr3/g;)Lr3/d;

    move-result-object p1

    new-instance v2, Lq3/c;

    iget-object v3, p0, Lq3/h;->f:Ll3/s;

    invoke-direct {v2, p0, v3, v0, p1}, Lq3/c;-><init>(Lq3/h;Ll3/s;Lq3/d;Lr3/d;)V

    iput-object v2, p0, Lq3/h;->m:Lq3/c;

    iput-object v2, p0, Lq3/h;->r:Lq3/c;

    monitor-enter p0

    :try_start_34
    iput-boolean v1, p0, Lq3/h;->n:Z

    iput-boolean v1, p0, Lq3/h;->o:Z
    :try_end_38
    .catchall {:try_start_34 .. :try_end_38} :catchall_47

    monitor-exit p0

    iget-boolean p1, p0, Lq3/h;->q:Z

    if-nez p1, :cond_3e

    return-object v2

    :cond_3e
    new-instance p1, Ljava/io/IOException;

    const-string/jumbo v0, "Canceled"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_47
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_4a
    :try_start_4a
    const-string p1, "Check failed."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_56
    const-string p1, "Check failed."

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_62
    const-string p1, "released"

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_6e
    .catchall {:try_start_4a .. :try_end_6e} :catchall_6e

    :catchall_6e
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public u()Z
    .registers 2

    iget-boolean v0, p0, Lq3/h;->q:Z

    return v0
.end method

.method public final v(Lq3/c;ZZLjava/io/IOException;)Ljava/io/IOException;
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(",
            "Lq3/c;",
            "ZZTE;)TE;"
        }
    .end annotation

    const-string/jumbo v0, "exchange"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lq3/h;->r:Lq3/c;

    invoke-static {p1, v0}, Le3/f;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_f

    return-object p4

    :cond_f
    monitor-enter p0

    const/4 p1, 0x0

    if-eqz p2, :cond_1e

    :try_start_13
    iget-boolean v0, p0, Lq3/h;->n:Z

    if-nez v0, :cond_24

    goto/32 :goto_1e

    :catchall_1a
    move-exception p1

    goto/32 :goto_62

    :cond_1e
    :goto_1e
    if-eqz p3, :cond_4a

    iget-boolean v0, p0, Lq3/h;->o:Z

    if-eqz v0, :cond_4a

    :cond_24
    if-eqz p2, :cond_28

    iput-boolean p1, p0, Lq3/h;->n:Z

    :cond_28
    if-eqz p3, :cond_2c

    iput-boolean p1, p0, Lq3/h;->o:Z

    :cond_2c
    iget-boolean p2, p0, Lq3/h;->n:Z

    const/4 p3, 0x1

    if-nez p2, :cond_39

    iget-boolean v0, p0, Lq3/h;->o:Z

    if-nez v0, :cond_39

    move v0, p3

    goto/32 :goto_3a

    :cond_39
    move v0, p1

    :goto_3a
    if-nez p2, :cond_45

    iget-boolean p2, p0, Lq3/h;->o:Z

    if-nez p2, :cond_45

    iget-boolean p2, p0, Lq3/h;->p:Z

    if-nez p2, :cond_45

    move p1, p3

    :cond_45
    move p2, p1

    move p1, v0

    goto/32 :goto_4b

    :cond_4a
    move p2, p1

    :goto_4b
    sget-object p3, Lu2/l;->a:Lu2/l;
    :try_end_4d
    .catchall {:try_start_13 .. :try_end_4d} :catchall_1a

    monitor-exit p0

    if-eqz p1, :cond_5a

    const/4 p1, 0x0

    iput-object p1, p0, Lq3/h;->r:Lq3/c;

    iget-object p1, p0, Lq3/h;->k:Lq3/i;

    if-eqz p1, :cond_5a

    invoke-virtual {p1}, Lq3/i;->n()V

    :cond_5a
    if-eqz p2, :cond_61

    invoke-direct {p0, p4}, Lq3/h;->d(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    return-object p1

    :cond_61
    return-object p4

    :goto_62
    monitor-exit p0

    throw p1
.end method

.method public final w(Ljava/io/IOException;)Ljava/io/IOException;
    .registers 4

    monitor-enter p0

    :try_start_1
    iget-boolean v0, p0, Lq3/h;->p:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_12

    iput-boolean v1, p0, Lq3/h;->p:Z

    iget-boolean v0, p0, Lq3/h;->n:Z

    if-nez v0, :cond_12

    iget-boolean v0, p0, Lq3/h;->o:Z

    if-nez v0, :cond_12

    const/4 v0, 0x1

    move v1, v0

    :cond_12
    sget-object v0, Lu2/l;->a:Lu2/l;
    :try_end_14
    .catchall {:try_start_1 .. :try_end_14} :catchall_1c

    monitor-exit p0

    if-eqz v1, :cond_1b

    invoke-direct {p0, p1}, Lq3/h;->d(Ljava/io/IOException;)Ljava/io/IOException;

    move-result-object p1

    :cond_1b
    return-object p1

    :catchall_1c
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final x()Ljava/lang/String;
    .registers 2

    iget-object v0, p0, Lq3/h;->c:Ll3/a0;

    invoke-virtual {v0}, Ll3/a0;->i()Ll3/v;

    move-result-object v0

    invoke-virtual {v0}, Ll3/v;->q()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final y()Ljava/net/Socket;
    .registers 8

    iget-object v0, p0, Lq3/h;->k:Lq3/i;

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    sget-boolean v1, Lm3/s;->e:Z

    if-eqz v1, :cond_3b

    invoke-static {v0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12

    goto/32 :goto_3b

    :cond_12
    new-instance v1, Ljava/lang/AssertionError;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "Thread "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v3, " MUST hold lock on "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v1

    :cond_3b
    :goto_3b
    invoke-virtual {v0}, Lq3/i;->f()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :goto_45
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, -0x1

    if-eqz v5, :cond_64

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/Reference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, p0}, Le3/f;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5f

    goto/32 :goto_65

    :cond_5f
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_45

    :cond_64
    move v4, v6

    :goto_65
    if-eq v4, v6, :cond_68

    const/4 v3, 0x1

    :cond_68
    if-eqz v3, :cond_8b

    invoke-interface {v1, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    const/4 v2, 0x0

    iput-object v2, p0, Lq3/h;->k:Lq3/i;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_8a

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lq3/i;->v(J)V

    iget-object v1, p0, Lq3/h;->e:Lq3/j;

    invoke-virtual {v1, v0}, Lq3/j;->c(Lq3/i;)Z

    move-result v1

    if-eqz v1, :cond_8a

    invoke-virtual {v0}, Lq3/i;->x()Ljava/net/Socket;

    move-result-object v0

    return-object v0

    :cond_8a
    return-object v2

    :cond_8b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string/jumbo v1, "Check failed."

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final z()Z
    .registers 5

    iget-object v0, p0, Lq3/h;->r:Lq3/c;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Lq3/c;->k()Z

    move-result v0

    if-ne v0, v1, :cond_10

    move v0, v1

    goto/32 :goto_11

    :cond_10
    move v0, v2

    :goto_11
    if-eqz v0, :cond_31

    iget-object v0, p0, Lq3/h;->j:Lq3/d;

    invoke-static {v0}, Le3/f;->b(Ljava/lang/Object;)V

    invoke-interface {v0}, Lq3/d;->b()Lq3/n;

    move-result-object v0

    iget-object v3, p0, Lq3/h;->r:Lq3/c;

    if-eqz v3, :cond_27

    invoke-virtual {v3}, Lq3/c;->h()Lq3/i;

    move-result-object v3

    goto/32 :goto_28

    :cond_27
    const/4 v3, 0x0

    :goto_28
    invoke-interface {v0, v3}, Lq3/n;->f(Lq3/i;)Z

    move-result v0

    if-eqz v0, :cond_31

    goto/32 :goto_32

    :cond_31
    move v1, v2

    :goto_32
    return v1
.end method
