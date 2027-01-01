.class public final Lr3/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Lr3/c$a;

.field private static final b:[Ljava/lang/String;

.field private static final c:[Ljava/text/DateFormat;


# direct methods
.method static constructor <clinit>()V
    .registers 16

    new-instance v0, Lr3/c$a;

    invoke-direct {v0}, Lr3/c$a;-><init>()V

    sput-object v0, Lr3/c;->a:Lr3/c$a;

    const-string/jumbo v1, "EEE, dd MMM yyyy HH:mm:ss zzz"

    const-string/jumbo v2, "EEEE, dd-MMM-yy HH:mm:ss zzz"

    const-string/jumbo v3, "EEE MMM d HH:mm:ss yyyy"

    const-string/jumbo v4, "EEE, dd-MMM-yyyy HH:mm:ss z"

    const-string/jumbo v5, "EEE, dd-MMM-yyyy HH-mm-ss z"

    const-string/jumbo v6, "EEE, dd MMM yy HH:mm:ss z"

    const-string/jumbo v7, "EEE dd-MMM-yyyy HH:mm:ss z"

    const-string/jumbo v8, "EEE dd MMM yyyy HH:mm:ss z"

    const-string/jumbo v9, "EEE dd-MMM-yyyy HH-mm-ss z"

    const-string/jumbo v10, "EEE dd-MMM-yy HH:mm:ss z"

    const-string/jumbo v11, "EEE dd MMM yy HH:mm:ss z"

    const-string/jumbo v12, "EEE,dd-MMM-yy HH:mm:ss z"

    const-string/jumbo v13, "EEE,dd-MMM-yyyy HH:mm:ss z"

    const-string/jumbo v14, "EEE, dd-MM-yyyy HH:mm:ss z"

    const-string/jumbo v15, "EEE MMM d yyyy HH:mm:ss z"

    filled-new-array/range {v1 .. v15}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lr3/c;->b:[Ljava/lang/String;

    array-length v0, v0

    new-array v0, v0, [Ljava/text/DateFormat;

    sput-object v0, Lr3/c;->c:[Ljava/text/DateFormat;

    return-void
.end method

.method public static final a(Ljava/lang/String;)Ljava/util/Date;
    .registers 11

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_11

    const/4 v0, 0x1

    goto/32 :goto_12

    :cond_11
    move v0, v1

    :goto_12
    const/4 v2, 0x0

    if-eqz v0, :cond_16

    return-object v2

    :cond_16
    new-instance v0, Ljava/text/ParsePosition;

    invoke-direct {v0, v1}, Ljava/text/ParsePosition;-><init>(I)V

    sget-object v3, Lr3/c;->a:Lr3/c$a;

    invoke-virtual {v3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/text/DateFormat;

    invoke-virtual {v3, p0, v0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v3

    invoke-virtual {v0}, Ljava/text/ParsePosition;->getIndex()I

    move-result v4

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    if-ne v4, v5, :cond_32

    return-object v3

    :cond_32
    sget-object v3, Lr3/c;->b:[Ljava/lang/String;

    monitor-enter v3

    :try_start_35
    array-length v4, v3

    move v5, v1

    :goto_37
    if-ge v5, v4, :cond_65

    sget-object v6, Lr3/c;->c:[Ljava/text/DateFormat;

    aget-object v7, v6, v5

    if-nez v7, :cond_51

    new-instance v7, Ljava/text/SimpleDateFormat;

    sget-object v8, Lr3/c;->b:[Ljava/lang/String;

    aget-object v8, v8, v5

    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v7, v8, v9}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sget-object v8, Lm3/s;->d:Ljava/util/TimeZone;

    invoke-virtual {v7, v8}, Ljava/text/SimpleDateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    aput-object v7, v6, v5

    :cond_51
    invoke-virtual {v0, v1}, Ljava/text/ParsePosition;->setIndex(I)V

    invoke-virtual {v7, p0, v0}, Ljava/text/DateFormat;->parse(Ljava/lang/String;Ljava/text/ParsePosition;)Ljava/util/Date;

    move-result-object v6

    invoke-virtual {v0}, Ljava/text/ParsePosition;->getIndex()I

    move-result v7
    :try_end_5c
    .catchall {:try_start_35 .. :try_end_5c} :catchall_69

    if-eqz v7, :cond_60

    monitor-exit v3

    return-object v6

    :cond_60
    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_37

    :cond_65
    :try_start_65
    sget-object p0, Lu2/l;->a:Lu2/l;
    :try_end_67
    .catchall {:try_start_65 .. :try_end_67} :catchall_69

    monitor-exit v3

    return-object v2

    :catchall_69
    move-exception p0

    monitor-exit v3

    throw p0
.end method

.method public static final b(Ljava/util/Date;)Ljava/lang/String;
    .registers 2

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lr3/c;->a:Lr3/c$a;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/text/DateFormat;

    invoke-virtual {v0, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string/jumbo v0, "format(...)"

    invoke-static {p0, v0}, Le3/f;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method
