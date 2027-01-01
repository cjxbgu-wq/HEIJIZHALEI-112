.class Lg0/b0;
.super Lg0/a0;
.source "SourceFile"


# static fields
.field private static f:Z = true


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method constructor <init>()V
    .registers 1

    invoke-direct {p0}, Lg0/a0;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Landroid/view/View;IIII)V
    .registers 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    sget-boolean v0, Lg0/b0;->f:Z

    if-eqz v0, :cond_d

    :try_start_4
    invoke-virtual {p1, p2, p3, p4, p5}, Landroid/view/View;->setLeftTopRightBottom(IIII)V
    :try_end_7
    .catch Ljava/lang/NoSuchMethodError; {:try_start_4 .. :try_end_7} :catch_a

    goto/32 :goto_d

    :catch_a
    const/4 p1, 0x0

    sput-boolean p1, Lg0/b0;->f:Z

    :cond_d
    :goto_d
    return-void
.end method
