.class Lcom/nvshen/chmp4/d$d;
.super Ljava/lang/Object;

# interfaces
.implements Ll3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nvshen/chmp4/d;->k(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/nvshen/chmp4/d$h;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Lcom/nvshen/chmp4/d;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x2c

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Lcom/nvshen/chmp4/d;Lcom/nvshen/chmp4/d$h;Ljava/lang/String;Ljava/lang/String;)V
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Lcom/nvshen/chmp4/d$d;->d:Lcom/nvshen/chmp4/d;

    iput-object p2, p0, Lcom/nvshen/chmp4/d$d;->a:Lcom/nvshen/chmp4/d$h;

    iput-object p3, p0, Lcom/nvshen/chmp4/d$d;->b:Ljava/lang/String;

    iput-object p4, p0, Lcom/nvshen/chmp4/d$d;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ll3/e;Ll3/c0;)V
    .registers 12

    const/16 p1, 0x1000

    new-array p1, p1, [B

    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/nvshen/chmp4/d$d;->c:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v1

    if-nez v1, :cond_14

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    :cond_14
    const/4 v1, 0x0

    :try_start_15
    invoke-virtual {p2}, Ll3/c0;->I()Ll3/d0;

    move-result-object v2

    invoke-virtual {v2}, Ll3/d0;->i()Ljava/io/InputStream;

    move-result-object v2
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_1d} :catch_96
    .catchall {:try_start_15 .. :try_end_1d} :catchall_7b

    :try_start_1d
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_22
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_22} :catch_76
    .catchall {:try_start_1d .. :try_end_22} :catchall_70

    :try_start_22
    invoke-virtual {p2}, Ll3/c0;->I()Ll3/d0;

    move-result-object p2

    invoke-virtual {p2}, Ll3/d0;->J()J

    move-result-wide v0

    const/4 p2, 0x0

    move v4, p2

    :goto_2c
    invoke-virtual {v2, p1}, Ljava/io/InputStream;->read([B)I

    move-result v5

    const/4 v6, -0x1

    if-eq v5, v6, :cond_4e

    add-int/2addr v4, v5

    invoke-virtual {v3, p1, p2, v5}, Ljava/io/FileOutputStream;->write([BII)V

    int-to-double v5, v4

    long-to-double v7, v0

    div-double/2addr v5, v7

    const-wide/high16 v7, 0x4059000000000000L    # 100.0

    mul-double/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    move-result-wide v5

    double-to-int v5, v5

    iget-object v6, p0, Lcom/nvshen/chmp4/d$d;->a:Lcom/nvshen/chmp4/d$h;

    const/16 v7, 0xc9

    iget-object v8, p0, Lcom/nvshen/chmp4/d$d;->c:Ljava/lang/String;

    invoke-interface {v6, v7, v5, v8}, Lcom/nvshen/chmp4/d$h;->a(IILjava/lang/String;)V

    goto/32 :goto_2c

    :cond_4e
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->flush()V

    iget-object p1, p0, Lcom/nvshen/chmp4/d$d;->a:Lcom/nvshen/chmp4/d$h;

    const/16 p2, 0xc8

    const/16 v0, 0x64

    iget-object v1, p0, Lcom/nvshen/chmp4/d$d;->c:Ljava/lang/String;

    invoke-interface {p1, p2, v0, v1}, Lcom/nvshen/chmp4/d$h;->a(IILjava/lang/String;)V
    :try_end_5c
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_5c} :catch_77
    .catchall {:try_start_22 .. :try_end_5c} :catchall_6c

    :try_start_5c
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_5f
    .catch Ljava/io/IOException; {:try_start_5c .. :try_end_5f} :catch_62

    goto/32 :goto_66

    :catch_62
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_66
    :try_start_66
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_69
    .catch Ljava/io/IOException; {:try_start_66 .. :try_end_69} :catch_ab

    goto/32 :goto_af

    :catchall_6c
    move-exception p1

    goto/32 :goto_72

    :catchall_70
    move-exception p1

    move-object v3, v1

    :goto_72
    move-object v1, v2

    goto/32 :goto_7d

    :catch_76
    move-object v3, v1

    :catch_77
    move-object v1, v2

    goto/32 :goto_97

    :catchall_7b
    move-exception p1

    move-object v3, v1

    :goto_7d
    if-eqz v1, :cond_89

    :try_start_7f
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_82
    .catch Ljava/io/IOException; {:try_start_7f .. :try_end_82} :catch_85

    goto/32 :goto_89

    :catch_85
    move-exception p2

    invoke-virtual {p2}, Ljava/io/IOException;->printStackTrace()V

    :cond_89
    :goto_89
    if-eqz v3, :cond_95

    :try_start_8b
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_8e
    .catch Ljava/io/IOException; {:try_start_8b .. :try_end_8e} :catch_91

    goto/32 :goto_95

    :catch_91
    move-exception p2

    invoke-virtual {p2}, Ljava/io/IOException;->printStackTrace()V

    :cond_95
    :goto_95
    throw p1

    :catch_96
    move-object v3, v1

    :goto_97
    if-eqz v1, :cond_a3

    :try_start_99
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_9c
    .catch Ljava/io/IOException; {:try_start_99 .. :try_end_9c} :catch_9f

    goto/32 :goto_a3

    :catch_9f
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :cond_a3
    :goto_a3
    if-eqz v3, :cond_af

    :try_start_a5
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_a8
    .catch Ljava/io/IOException; {:try_start_a5 .. :try_end_a8} :catch_ab

    goto/32 :goto_af

    :catch_ab
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :cond_af
    :goto_af
    return-void
.end method

.method public b(Ll3/e;Ljava/io/IOException;)V
    .registers 6

    invoke-virtual {p2}, Ljava/io/IOException;->printStackTrace()V

    iget-object p1, p0, Lcom/nvshen/chmp4/d$d;->a:Lcom/nvshen/chmp4/d$h;

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x1f4

    const/4 v2, 0x0

    invoke-interface {p1, v1, v2, v0}, Lcom/nvshen/chmp4/d$h;->a(IILjava/lang/String;)V

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v0, "download "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/nvshen/chmp4/d$d;->b:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, ",to "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/nvshen/chmp4/d$d;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, "fail,"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string/jumbo p2, "download"

    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
