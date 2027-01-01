.class final Lk2/g;
.super Landroid/os/Handler;
.source "SourceFile"


# instance fields
.field private final a:Landroid/os/Handler;


# direct methods
.method constructor <init>(Landroid/os/Handler;)V
    .registers 2

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    iput-object p1, p0, Lk2/g;->a:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .registers 3

    :try_start_0
    iget-object v0, p0, Lk2/g;->a:Landroid/os/Handler;

    invoke-virtual {v0, p1}, Landroid/os/Handler;->handleMessage(Landroid/os/Message;)V
    :try_end_5
    .catch Landroid/view/WindowManager$BadTokenException; {:try_start_0 .. :try_end_5} :catch_c
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_5} :catch_8

    goto/32 :goto_10

    :catch_8
    move-exception p1

    goto/32 :goto_d

    :catch_c
    move-exception p1

    :goto_d
    invoke-virtual {p1}, Ljava/lang/RuntimeException;->printStackTrace()V

    :goto_10
    return-void
.end method
