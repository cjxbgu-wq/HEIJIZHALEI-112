package j3;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public final class k {
    /* JADX INFO: Access modifiers changed from: private */
    public static final h d(Matcher matcher, int i4, CharSequence charSequence) {
        if (matcher.find(i4)) {
            return new i(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g3.f e(MatchResult matchResult) {
        return g3.l.h(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g3.f f(MatchResult matchResult, int i4) {
        return g3.l.h(matchResult.start(i4), matchResult.end(i4));
    }
}
