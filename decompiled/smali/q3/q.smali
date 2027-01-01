.class public final Lq3/q;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ljava/io/IOException;)Z
    .registers 3

    const-string/jumbo v0, "e"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Ljava/net/ProtocolException;

    const/4 v1, 0x0

    if-eqz v0, :cond_e

    goto/32 :goto_30

    :cond_e
    instance-of v0, p0, Ljava/io/InterruptedIOException;

    if-eqz v0, :cond_15

    goto/32 :goto_30

    :cond_15
    instance-of v0, p0, Ljavax/net/ssl/SSLHandshakeException;

    if-eqz v0, :cond_24

    invoke-virtual {p0}, Ljava/io/IOException;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Ljava/security/cert/CertificateException;

    if-eqz v0, :cond_24

    goto/32 :goto_30

    :cond_24
    instance-of v0, p0, Ljavax/net/ssl/SSLPeerUnverifiedException;

    if-eqz v0, :cond_2b

    goto/32 :goto_30

    :cond_2b
    instance-of p0, p0, Ljavax/net/ssl/SSLException;

    if-eqz p0, :cond_30

    const/4 v1, 0x1

    :cond_30
    :goto_30
    return v1
.end method
