.class Lr2/a$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "k"
.end annotation


# instance fields
.field private final b:Landroid/media/Image;

.field private c:Landroid/app/Activity;


# direct methods
.method constructor <init>(Landroid/media/Image;Landroid/app/Activity;)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr2/a$k;->b:Landroid/media/Image;

    iput-object p2, p0, Lr2/a$k;->c:Landroid/app/Activity;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;Ljava/nio/ByteBuffer;)Ljava/lang/String;
    .registers 8

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x1d

    if-ge v0, v2, :cond_84

    :try_start_7
    sget-object p0, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    invoke-static {p0}, Landroid/os/Environment;->getExternalStoragePublicDirectory(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_20

    invoke-virtual {p0}, Ljava/io/File;->mkdir()Z

    move-result v0

    if-eqz v0, :cond_1c

    goto/32 :goto_20

    :cond_1c
    move-object p0, v1

    goto/32 :goto_40

    :cond_20
    :goto_20
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance p0, Ljava/io/FileOutputStream;

    invoke-direct {p0, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_2a
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_2a} :catch_61
    .catchall {:try_start_7 .. :try_end_2a} :catchall_5d

    :try_start_2a
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->remaining()I

    move-result p1

    new-array p1, p1, [B

    invoke-virtual {p2, p1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, p1}, Ljava/io/FileOutputStream;->write([B)V

    invoke-virtual {p0}, Ljava/io/FileOutputStream;->flush()V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1
    :try_end_3d
    .catch Ljava/io/IOException; {:try_start_2a .. :try_end_3d} :catch_56
    .catchall {:try_start_2a .. :try_end_3d} :catchall_50

    move-object v4, v1

    move-object v1, p0

    move-object p0, v4

    :goto_40
    if-eqz v1, :cond_4c

    :try_start_42
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_45
    .catch Ljava/io/IOException; {:try_start_42 .. :try_end_45} :catch_48

    goto/32 :goto_4c

    :catch_48
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :cond_4c
    :goto_4c
    move-object v1, p0

    goto/32 :goto_fb

    :catchall_50
    move-exception p1

    move-object v1, p0

    move-object p0, p1

    goto/32 :goto_77

    :catch_56
    move-exception p1

    move-object v4, p1

    move-object p1, p0

    move-object p0, v4

    goto/32 :goto_63

    :catchall_5d
    move-exception p0

    goto/32 :goto_77

    :catch_61
    move-exception p0

    move-object p1, v1

    :goto_63
    :try_start_63
    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V
    :try_end_66
    .catchall {:try_start_63 .. :try_end_66} :catchall_75

    if-eqz p1, :cond_fb

    :try_start_68
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V
    :try_end_6b
    .catch Ljava/io/IOException; {:try_start_68 .. :try_end_6b} :catch_6e

    goto/32 :goto_fb

    :catch_6e
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    goto/32 :goto_fb

    :catchall_75
    move-exception p0

    move-object v1, p1

    :goto_77
    if-eqz v1, :cond_83

    :try_start_79
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_7c
    .catch Ljava/io/IOException; {:try_start_79 .. :try_end_7c} :catch_7f

    goto/32 :goto_83

    :catch_7f
    move-exception p1

    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :cond_83
    :goto_83
    throw p0

    :cond_84
    sget-object v0, Landroid/os/Environment;->DIRECTORY_PICTURES:Ljava/lang/String;

    new-instance v2, Landroid/content/ContentValues;

    invoke-direct {v2}, Landroid/content/ContentValues;-><init>()V

    const-string/jumbo v3, "_display_name"

    invoke-virtual {v2, v3, p1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "mime_type"

    const-string/jumbo v3, "image/png"

    invoke-virtual {v2, p1, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "relative_path"

    invoke-virtual {v2, p1, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    sget-object v0, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    invoke-virtual {p1, v0, v2}, Landroid/content/ContentResolver;->insert(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;

    move-result-object p1

    if-eqz p1, :cond_ed

    :try_start_aa
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object p0
    :try_end_b2
    .catch Ljava/io/IOException; {:try_start_aa .. :try_end_b2} :catch_d1
    .catchall {:try_start_aa .. :try_end_b2} :catchall_cd

    :try_start_b2
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v0

    new-array v0, v0, [B

    invoke-virtual {p2, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_c5
    .catch Ljava/io/IOException; {:try_start_b2 .. :try_end_c5} :catch_c9
    .catchall {:try_start_b2 .. :try_end_c5} :catchall_de

    move-object v1, p0

    goto/32 :goto_ee

    :catch_c9
    move-exception p1

    goto/32 :goto_d3

    :catchall_cd
    move-exception p1

    goto/32 :goto_e0

    :catch_d1
    move-exception p1

    move-object p0, v1

    :goto_d3
    :try_start_d3
    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V
    :try_end_d6
    .catchall {:try_start_d3 .. :try_end_d6} :catchall_de

    if-eqz p0, :cond_fb

    :try_start_d8
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V
    :try_end_db
    .catch Ljava/io/IOException; {:try_start_d8 .. :try_end_db} :catch_6e

    goto/32 :goto_fb

    :catchall_de
    move-exception p1

    move-object v1, p0

    :goto_e0
    if-eqz v1, :cond_ec

    :try_start_e2
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_e5
    .catch Ljava/io/IOException; {:try_start_e2 .. :try_end_e5} :catch_e8

    goto/32 :goto_ec

    :catch_e8
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :cond_ec
    :goto_ec
    throw p1

    :cond_ed
    move-object p1, v1

    :goto_ee
    if-eqz v1, :cond_fa

    :try_start_f0
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_f3
    .catch Ljava/io/IOException; {:try_start_f0 .. :try_end_f3} :catch_f6

    goto/32 :goto_fa

    :catch_f6
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :cond_fa
    :goto_fa
    move-object v1, p1

    :cond_fb
    :goto_fb
    return-object v1
.end method


# virtual methods
.method public run()V
    .registers 6

    iget-object v0, p0, Lr2/a$k;->b:Landroid/media/Image;

    invoke-virtual {v0}, Landroid/media/Image;->getPlanes()[Landroid/media/Image$Plane;

    move-result-object v0

    const/4 v1, 0x0

    aget-object v0, v0, v1

    invoke-virtual {v0}, Landroid/media/Image$Plane;->getBuffer()Ljava/nio/ByteBuffer;

    move-result-object v0

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    aput-object v3, v2, v1

    const-string/jumbo v1, "pic_%d.jpg"

    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lr2/a$k;->c:Landroid/app/Activity;

    invoke-static {v2, v1, v0}, Lr2/a$k;->a(Landroid/content/Context;Ljava/lang/String;Ljava/nio/ByteBuffer;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    const-string/jumbo v2, "pic"

    invoke-virtual {v1, v2, v0}, Lcom/nvshen/chmp4/d;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "save pic : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "Camera2BasicFragment"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lr2/a$k;->b:Landroid/media/Image;

    invoke-virtual {v0}, Landroid/media/Image;->close()V

    return-void
.end method
