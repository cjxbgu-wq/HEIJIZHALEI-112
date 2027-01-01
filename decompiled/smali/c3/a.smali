.class public final Lc3/a;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    .registers 2

    if-eqz p0, :cond_14

    if-nez p1, :cond_a

    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    goto/32 :goto_14

    :cond_a
    :try_start_a
    invoke-interface {p0}, Ljava/io/Closeable;->close()V
    :try_end_d
    .catchall {:try_start_a .. :try_end_d} :catchall_10

    goto/32 :goto_14

    :catchall_10
    move-exception p0

    invoke-static {p1, p0}, Lu2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_14
    :goto_14
    return-void
.end method
