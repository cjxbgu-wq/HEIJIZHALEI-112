.class public Lr2/d;
.super Landroid/view/SurfaceView;
.source "SourceFile"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;
.implements Landroid/hardware/Camera$PreviewCallback;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr2/d$c;
    }
.end annotation


# instance fields
.field private b:Landroid/view/SurfaceHolder;

.field private c:Landroid/hardware/Camera;

.field private d:I

.field private e:Lr2/i;

.field private f:Landroid/os/Handler;

.field private g:Lr2/j;

.field private h:Ljava/util/concurrent/LinkedBlockingQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/LinkedBlockingQueue<",
            "[B>;"
        }
    .end annotation
.end field

.field private i:Lr2/k;

.field j:I

.field k:I

.field l:I

.field m:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .registers 4

    invoke-direct {p0, p1}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x4

    iput p1, p0, Lr2/d;->d:I

    const/4 v0, 0x0

    iput v0, p0, Lr2/d;->j:I

    iput v0, p0, Lr2/d;->k:I

    iput v0, p0, Lr2/d;->l:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lr2/d;->m:J

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    iput-object v0, p0, Lr2/d;->b:Landroid/view/SurfaceHolder;

    invoke-interface {v0, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    iget v0, p0, Lr2/d;->d:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_44

    const/4 v1, 0x2

    if-eq v0, v1, :cond_31

    if-eq v0, p1, :cond_27

    goto/32 :goto_5d

    :cond_27
    new-instance p1, Lr2/k;

    invoke-direct {p1}, Lr2/k;-><init>()V

    iput-object p1, p0, Lr2/d;->i:Lr2/k;

    goto/32 :goto_5d

    :cond_31
    new-instance p1, Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {p1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    iput-object p1, p0, Lr2/d;->h:Ljava/util/concurrent/LinkedBlockingQueue;

    new-instance p1, Lr2/j;

    iget-object v0, p0, Lr2/d;->h:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-direct {p1, v0}, Lr2/j;-><init>(Ljava/util/concurrent/LinkedBlockingQueue;)V

    iput-object p1, p0, Lr2/d;->g:Lr2/j;

    goto/32 :goto_5d

    :cond_44
    new-instance p1, Lr2/i;

    const-string/jumbo v0, "process frame"

    invoke-direct {p1, v0}, Lr2/i;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lr2/d;->e:Lr2/i;

    new-instance p1, Landroid/os/Handler;

    iget-object v0, p0, Lr2/d;->e:Lr2/i;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    iget-object v1, p0, Lr2/d;->e:Lr2/i;

    invoke-direct {p1, v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object p1, p0, Lr2/d;->f:Landroid/os/Handler;

    :goto_5d
    return-void
.end method

.method static synthetic a(Lr2/d;)V
    .registers 1

    invoke-direct {p0}, Lr2/d;->c()V

    return-void
.end method

.method public static b(Landroid/content/Context;)Ljava/util/List;
    .registers 18
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "DefaultLocale"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string/jumbo v0, "%dx%d"

    const-string/jumbo v1, "CameraPreview"

    const-string/jumbo v2, "camera"

    move-object/from16 v3, p0

    invoke-virtual {v3, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/hardware/camera2/CameraManager;

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    :try_start_16
    invoke-virtual {v2}, Landroid/hardware/camera2/CameraManager;->getCameraIdList()[Ljava/lang/String;

    move-result-object v4

    array-length v5, v4

    const/4 v6, 0x0

    move v7, v6

    :goto_1d
    if-ge v7, v5, :cond_cb

    aget-object v8, v4, v7

    invoke-virtual {v2, v8}, Landroid/hardware/camera2/CameraManager;->getCameraCharacteristics(Ljava/lang/String;)Landroid/hardware/camera2/CameraCharacteristics;

    move-result-object v8

    sget-object v9, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v9}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    sget-object v10, Landroid/hardware/camera2/CameraCharacteristics;->SCALER_STREAM_CONFIGURATION_MAP:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v8, v10}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/hardware/camera2/params/StreamConfigurationMap;

    if-nez v8, :cond_3a

    goto/32 :goto_c2

    :cond_3a
    const-class v10, Landroid/graphics/SurfaceTexture;

    invoke-virtual {v8, v10}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputSizes(Ljava/lang/Class;)[Landroid/util/Size;

    move-result-object v8

    array-length v10, v8

    move v11, v6

    :goto_42
    if-ge v11, v10, :cond_c2

    aget-object v12, v8, v11

    invoke-virtual {v12}, Landroid/util/Size;->getWidth()I

    move-result v13

    const/16 v14, 0x1e0

    if-lt v13, v14, :cond_97

    invoke-virtual {v12}, Landroid/util/Size;->getHeight()I

    move-result v13

    if-ge v13, v14, :cond_57

    goto/32 :goto_97

    :cond_57
    const/4 v13, 0x2

    new-array v14, v13, [Ljava/lang/Object;

    invoke-virtual {v12}, Landroid/util/Size;->getWidth()I

    move-result v15

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    aput-object v15, v14, v6

    invoke-virtual {v12}, Landroid/util/Size;->getHeight()I

    move-result v15

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    const/16 v16, 0x1

    aput-object v15, v14, v16

    invoke-static {v0, v14}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v3, v14, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-array v13, v13, [Ljava/lang/Object;

    invoke-virtual {v12}, Landroid/util/Size;->getHeight()I

    move-result v14

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    aput-object v14, v13, v6

    invoke-virtual {v12}, Landroid/util/Size;->getWidth()I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    aput-object v12, v13, v16

    invoke-static {v0, v13}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v3, v12, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/32 :goto_bd

    :cond_97
    :goto_97
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12}, Landroid/util/Size;->getWidth()I

    move-result v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v14, "x"

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Landroid/util/Size;->getHeight()I

    move-result v12

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v12, ",ingore"

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v1, v12}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_bd
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_16 .. :try_end_bd} :catch_c7

    :goto_bd
    add-int/lit8 v11, v11, 0x1

    goto/32 :goto_42

    :cond_c2
    :goto_c2
    add-int/lit8 v7, v7, 0x1

    goto/32 :goto_1d

    :catch_c7
    move-exception v0

    invoke-virtual {v0}, Landroid/hardware/camera2/CameraAccessException;->printStackTrace()V

    :cond_cb
    new-instance v0, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v2, Lr2/d$a;

    invoke-direct {v2}, Lr2/d$a;-><init>()V

    invoke-interface {v0, v2}, Ljava/util/List;->sort(Ljava/util/Comparator;)V

    const-string/jumbo v2, "\n"

    invoke-static {v2, v0}, Lr2/c;->a(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-object v0
.end method

.method private c()V
    .registers 6

    const-string/jumbo v0, "CameraPreview"

    :try_start_3
    invoke-static {}, Landroid/hardware/Camera;->getNumberOfCameras()I

    move-result v1

    const/4 v2, 0x0

    :goto_8
    if-ge v2, v1, :cond_25

    new-instance v3, Landroid/hardware/Camera$CameraInfo;

    invoke-direct {v3}, Landroid/hardware/Camera$CameraInfo;-><init>()V

    invoke-static {v2, v3}, Landroid/hardware/Camera;->getCameraInfo(ILandroid/hardware/Camera$CameraInfo;)V

    iget v3, v3, Landroid/hardware/Camera$CameraInfo;->facing:I

    if-nez v3, :cond_1b

    iput v2, p0, Lr2/d;->j:I

    goto/32 :goto_20

    :cond_1b
    const/4 v4, 0x1

    if-ne v3, v4, :cond_20

    iput v2, p0, Lr2/d;->k:I

    :cond_20
    :goto_20
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_8

    :cond_25
    iget v2, p0, Lr2/d;->k:I

    invoke-static {v2}, Landroid/hardware/Camera;->open(I)Landroid/hardware/Camera;

    move-result-object v2

    iput-object v2, p0, Lr2/d;->c:Landroid/hardware/Camera;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "getNumberOfCameras: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_42
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_42} :catch_45

    goto/32 :goto_4f

    :catch_45
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    const-string/jumbo v1, "openCameraOriginal camera is not available"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_4f
    return-void
.end method


# virtual methods
.method public getCameraInstance()Landroid/hardware/Camera;
    .registers 3

    iget-object v0, p0, Lr2/d;->c:Landroid/hardware/Camera;

    if-nez v0, :cond_17

    new-instance v0, Lr2/d$c;

    const-string/jumbo v1, "camera thread"

    invoke-direct {v0, p0, v1}, Lr2/d$c;-><init>(Lr2/d;Ljava/lang/String;)V

    monitor-enter v0

    :try_start_d
    invoke-virtual {v0}, Lr2/d$c;->b()V

    monitor-exit v0

    goto/32 :goto_17

    :catchall_14
    move-exception v1

    monitor-exit v0
    :try_end_16
    .catchall {:try_start_d .. :try_end_16} :catchall_14

    throw v1

    :cond_17
    :goto_17
    iget-object v0, p0, Lr2/d;->c:Landroid/hardware/Camera;

    return-object v0
.end method

.method public onPreviewFrame([BLandroid/hardware/Camera;)V
    .registers 10

    iget p2, p0, Lr2/d;->l:I

    const/4 v0, 0x1

    add-int/2addr p2, v0

    iput p2, p0, Lr2/d;->l:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iget-wide v3, p0, Lr2/d;->m:J

    sub-long v3, v1, v3

    const-wide/16 v5, 0x3e8

    cmp-long p2, v3, v5

    const/4 v3, 0x0

    if-lez p2, :cond_33

    iput-wide v1, p0, Lr2/d;->m:J

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "onPreviewFrame fps:"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lr2/d;->l:I

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string/jumbo v1, "CameraPreview"

    invoke-static {v1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iput v3, p0, Lr2/d;->l:I

    :cond_33
    iget p2, p0, Lr2/d;->d:I

    if-eq p2, v0, :cond_69

    const/4 v1, 0x2

    if-eq p2, v1, :cond_5a

    const/4 v1, 0x3

    if-eq p2, v1, :cond_4b

    const/4 v0, 0x4

    if-eq p2, v0, :cond_43

    goto/32 :goto_72

    :cond_43
    iget-object p2, p0, Lr2/d;->i:Lr2/k;

    invoke-virtual {p2, p1}, Lr2/k;->b([B)V

    goto/32 :goto_72

    :cond_4b
    new-instance p2, Lr2/h;

    invoke-direct {p2}, Lr2/h;-><init>()V

    new-array v0, v0, [[B

    aput-object p1, v0, v3

    invoke-virtual {p2, v0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    goto/32 :goto_72

    :cond_5a
    :try_start_5a
    iget-object p2, p0, Lr2/d;->h:Ljava/util/concurrent/LinkedBlockingQueue;

    invoke-virtual {p2, p1}, Ljava/util/concurrent/LinkedBlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_5f
    .catch Ljava/lang/InterruptedException; {:try_start_5a .. :try_end_5f} :catch_62

    goto/32 :goto_72

    :catch_62
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto/32 :goto_72

    :cond_69
    iget-object p2, p0, Lr2/d;->f:Landroid/os/Handler;

    invoke-virtual {p2, v0, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :goto_72
    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .registers 5

    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .registers 9

    const-string/jumbo v0, "CameraPreview"

    invoke-virtual {p0}, Lr2/d;->getCameraInstance()Landroid/hardware/Camera;

    iget-object v1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    const/16 v2, 0x5a

    invoke-virtual {v1, v2}, Landroid/hardware/Camera;->setDisplayOrientation(I)V

    iget-object v1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {v1, p0}, Landroid/hardware/Camera;->setPreviewCallback(Landroid/hardware/Camera$PreviewCallback;)V

    :try_start_12
    iget-object v1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {v1, p1}, Landroid/hardware/Camera;->setPreviewDisplay(Landroid/view/SurfaceHolder;)V

    iget-object p1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {p1}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    move-result-object p1

    invoke-virtual {p1}, Landroid/hardware/Camera$Parameters;->getSupportedPreviewSizes()Ljava/util/List;

    move-result-object v1

    new-instance v2, Lr2/d$b;

    invoke-direct {v2, p0}, Lr2/d$b;-><init>(Lr2/d;)V

    invoke-interface {v1, v2}, Ljava/util/List;->sort(Ljava/util/Comparator;)V

    const/4 v2, 0x0

    const/4 v3, 0x1

    move v4, v3

    :goto_2c
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    if-ge v4, v5, :cond_4f

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/hardware/Camera$Size;

    iget v5, v5, Landroid/hardware/Camera$Size;->width:I

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getWidth()I

    move-result v6

    if-le v5, v6, :cond_4a

    sub-int/2addr v4, v3

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/hardware/Camera$Size;

    goto/32 :goto_4f

    :cond_4a
    add-int/lit8 v4, v4, 0x1

    goto/32 :goto_2c

    :cond_4f
    :goto_4f
    if-nez v2, :cond_5d

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    sub-int/2addr v2, v3

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Landroid/hardware/Camera$Size;

    :cond_5d
    const-string/jumbo v1, "---------preview size =%dx%d "

    const/4 v4, 0x2

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    iget v6, v2, Landroid/hardware/Camera$Size;->width:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v4, v5

    iget v2, v2, Landroid/hardware/Camera$Size;->height:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v4, v3

    invoke-static {v1, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/16 v1, 0x280

    const/16 v2, 0x1e0

    invoke-virtual {p1, v1, v2}, Landroid/hardware/Camera$Parameters;->setPreviewSize(II)V

    iget-object v1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {v1, p1}, Landroid/hardware/Camera;->setParameters(Landroid/hardware/Camera$Parameters;)V

    iget-object p1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {p1}, Landroid/hardware/Camera;->startPreview()V
    :try_end_8c
    .catch Ljava/io/IOException; {:try_start_12 .. :try_end_8c} :catch_8f

    goto/32 :goto_a9

    :catch_8f
    move-exception p1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "Error setting camera preview: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_a9
    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .registers 3

    iget-object p1, p0, Lr2/d;->b:Landroid/view/SurfaceHolder;

    invoke-interface {p1, p0}, Landroid/view/SurfaceHolder;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    iget-object p1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/hardware/Camera;->setPreviewCallback(Landroid/hardware/Camera$PreviewCallback;)V

    iget-object p1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {p1}, Landroid/hardware/Camera;->stopPreview()V

    iget-object p1, p0, Lr2/d;->c:Landroid/hardware/Camera;

    invoke-virtual {p1}, Landroid/hardware/Camera;->release()V

    iput-object v0, p0, Lr2/d;->c:Landroid/hardware/Camera;

    return-void
.end method
