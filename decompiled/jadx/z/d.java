package z;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\admin\Desktop\安卓相机源码\_work_target\unmmp_out\classes_restored.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f6644a;

    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final d f6645a;

        a(d dVar) {
            this.f6645a = dVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
            c cVarA = this.f6645a.a(i4);
            if (cVarA == null) {
                return null;
            }
            return cVarA.s0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i4) {
            List<c> listB = this.f6645a.b(str, i4);
            if (listB == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listB.size();
            for (int i5 = 0; i5 < size; i5++) {
                arrayList.add(listB.get(i5).s0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i4, int i5, Bundle bundle) {
            return this.f6645a.e(i4, i5, bundle);
        }
    }

    static class b extends a {
        b(d dVar) {
            super(dVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i4) {
            c cVarC = this.f6645a.c(i4);
            if (cVarC == null) {
                return null;
            }
            return cVarC.s0();
        }
    }

    public d() {
        this.f6644a = new b(this);
    }

    public d(Object obj) {
        this.f6644a = obj;
    }

    public c a(int i4) {
        return null;
    }

    public List<c> b(String str, int i4) {
        return null;
    }

    public c c(int i4) {
        return null;
    }

    public Object d() {
        return this.f6644a;
    }

    public boolean e(int i4, int i5, Bundle bundle) {
        return false;
    }
}
