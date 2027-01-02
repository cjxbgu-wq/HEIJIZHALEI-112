package pkg_g;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import java.util.Iterator;
import java.util.Map;

abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f3746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<pkg_s.b, MenuItem> f3747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<pkg_s.c, SubMenu> f3748c;

    b(Context context) {
        this.f3746a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof pkg_s.b)) {
            return menuItem;
        }
        pkg_s.b bVar = (pkg_s.b) menuItem;
        if (this.f3747b == null) {
            this.f3747b = new pkg_k.a();
        }
        MenuItem menuItem2 = this.f3747b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f3746a, bVar);
        this.f3747b.put(bVar, cVar);
        return cVar;
    }

    final SubMenu d(SubMenu subMenu) {
        if (!(subMenu instanceof pkg_s.c)) {
            return subMenu;
        }
        pkg_s.c cVar = (pkg_s.c) subMenu;
        if (this.f3748c == null) {
            this.f3748c = new pkg_k.a();
        }
        SubMenu subMenu2 = this.f3748c.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        f fVar = new f(this.f3746a, cVar);
        this.f3748c.put(cVar, fVar);
        return fVar;
    }

    final void e() {
        Map<pkg_s.b, MenuItem> map = this.f3747b;
        if (map != null) {
            map.clear();
        }
        Map<pkg_s.c, SubMenu> map2 = this.f3748c;
        if (map2 != null) {
            map2.clear();
        }
    }

    final void f(int i4) {
        Map<pkg_s.b, MenuItem> map = this.f3747b;
        if (map == null) {
            return;
        }
        Iterator<pkg_s.b> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (i4 == it.next().getGroupId()) {
                it.remove();
            }
        }
    }

    final void g(int i4) {
        Map<pkg_s.b, MenuItem> map = this.f3747b;
        if (map == null) {
            return;
        }
        Iterator<pkg_s.b> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (i4 == it.next().getItemId()) {
                it.remove();
                return;
            }
        }
    }
}
