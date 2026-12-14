package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: ef1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class MenuC3957ef1 implements Menu {
    public static final int[] u = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public InterfaceC3422cf1 e;
    public final ArrayList f;
    public final ArrayList g;
    public boolean h;
    public final ArrayList i;
    public final ArrayList j;
    public boolean k;
    public CharSequence l;
    public MenuItemC5295jf1 s;
    public boolean m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final ArrayList q = new ArrayList();
    public final CopyOnWriteArrayList r = new CopyOnWriteArrayList();
    public boolean t = false;

    public MenuC3957ef1(Context context) {
        boolean zB;
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = true;
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            if (Build.VERSION.SDK_INT >= 28) {
                zB = LL2.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z = true;
            }
        }
        this.d = z;
    }

    public final MenuItemC5295jf1 a(int i, int i2, int i3, CharSequence charSequence) {
        int i4;
        int i5 = ((-65536) & i3) >> 16;
        if (i5 < 0 || i5 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i6 = (u[i5] << 16) | (65535 & i3);
        MenuItemC5295jf1 menuItemC5295jf1 = new MenuItemC5295jf1(this, i, i2, i3, i6, charSequence);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((MenuItemC5295jf1) arrayList.get(size)).d <= i6) {
                i4 = size + 1;
                arrayList.add(i4, menuItemC5295jf1);
                o(true);
                return menuItemC5295jf1;
            }
        }
        i4 = 0;
        arrayList.add(i4, menuItemC5295jf1);
        o(true);
        return menuItemC5295jf1;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItemC5295jf1 menuItemC5295jf1A = a(i, i2, i3, resolveInfo.loadLabel(packageManager));
            menuItemC5295jf1A.setIcon(resolveInfo.loadIcon(packageManager));
            menuItemC5295jf1A.g = intent2;
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = menuItemC5295jf1A;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(InterfaceC9314yf1 interfaceC9314yf1, Context context) {
        this.r.add(new WeakReference(interfaceC9314yf1));
        interfaceC9314yf1.h(context, this);
        this.k = true;
    }

    public final void c(boolean z) {
        if (this.p) {
            return;
        }
        this.p = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.r;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9314yf1 interfaceC9314yf1 = (InterfaceC9314yf1) weakReference.get();
            if (interfaceC9314yf1 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC9314yf1.g(this, z);
            }
        }
        this.p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemC5295jf1 menuItemC5295jf1 = this.s;
        if (menuItemC5295jf1 != null) {
            d(menuItemC5295jf1);
        }
        this.f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(MenuItemC5295jf1 menuItemC5295jf1) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.r;
        boolean zB = false;
        if (!copyOnWriteArrayList.isEmpty() && this.s == menuItemC5295jf1) {
            s();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC9314yf1 interfaceC9314yf1 = (InterfaceC9314yf1) weakReference.get();
                if (interfaceC9314yf1 != null) {
                    zB = interfaceC9314yf1.b(menuItemC5295jf1);
                    if (zB) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            r();
            if (zB) {
                this.s = null;
            }
        }
        return zB;
    }

    public boolean e(MenuC3957ef1 menuC3957ef1, MenuItem menuItem) {
        InterfaceC3422cf1 interfaceC3422cf1 = this.e;
        if (interfaceC3422cf1 == null) {
            return false;
        }
        interfaceC3422cf1.a(menuItem);
        return false;
    }

    public boolean f(MenuItemC5295jf1 menuItemC5295jf1) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.r;
        boolean zD = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9314yf1 interfaceC9314yf1 = (InterfaceC9314yf1) weakReference.get();
            if (interfaceC9314yf1 != null) {
                zD = interfaceC9314yf1.d(menuItemC5295jf1);
                if (zD) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        r();
        if (zD) {
            this.s = menuItemC5295jf1;
        }
        return zD;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList.get(i2);
            if (menuItemC5295jf1.a == i) {
                return menuItemC5295jf1;
            }
            if (menuItemC5295jf1.hasSubMenu() && (menuItemFindItem = menuItemC5295jf1.o.findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final MenuItemC5295jf1 g(int i, KeyEvent keyEvent) {
        ArrayList arrayList = this.q;
        arrayList.clear();
        h(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (MenuItemC5295jf1) arrayList.get(0);
        }
        boolean zM = m();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList.get(i2);
            char c = zM ? menuItemC5295jf1.j : menuItemC5295jf1.h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zM && c == '\b' && i == 67))) {
                return menuItemC5295jf1;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return (MenuItem) this.f.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    public final void h(List list, int i, KeyEvent keyEvent) {
        boolean zM = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList.get(i2);
                if (menuItemC5295jf1.hasSubMenu()) {
                    menuItemC5295jf1.o.h(list, i, keyEvent);
                }
                char c = zM ? menuItemC5295jf1.j : menuItemC5295jf1.h;
                if ((modifiers & 69647) == ((zM ? menuItemC5295jf1.k : menuItemC5295jf1.i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if (c != cArr[0] && c != cArr[2]) {
                        if (zM && c == '\b') {
                            if (i == 67) {
                            }
                        }
                    }
                    if (menuItemC5295jf1.isEnabled()) {
                        list.add(menuItemC5295jf1);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((MenuItemC5295jf1) arrayList.get(i)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList arrayListK = k();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.r;
            boolean zJ = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                InterfaceC9314yf1 interfaceC9314yf1 = (InterfaceC9314yf1) weakReference.get();
                if (interfaceC9314yf1 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zJ |= interfaceC9314yf1.j();
                }
            }
            ArrayList arrayList = this.i;
            ArrayList arrayList2 = this.j;
            if (zJ) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListK.size();
                for (int i = 0; i < size; i++) {
                    MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayListK.get(i);
                    if (menuItemC5295jf1.d()) {
                        arrayList.add(menuItemC5295jf1);
                    } else {
                        arrayList2.add(menuItemC5295jf1);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(k());
            }
            this.k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return g(i, keyEvent) != null;
    }

    public MenuC3957ef1 j() {
        return this;
    }

    public final ArrayList k() {
        boolean z = this.h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList2.get(i);
            if (menuItemC5295jf1.isVisible()) {
                arrayList.add(menuItemC5295jf1);
            }
        }
        this.h = false;
        this.k = true;
        return arrayList;
    }

    public boolean l() {
        return this.t;
    }

    public boolean m() {
        return this.c;
    }

    public boolean n() {
        return this.d;
    }

    public final void o(boolean z) {
        if (this.m) {
            this.n = true;
            if (z) {
                this.o = true;
                return;
            }
            return;
        }
        if (z) {
            this.h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.r;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        s();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            InterfaceC9314yf1 interfaceC9314yf1 = (InterfaceC9314yf1) weakReference.get();
            if (interfaceC9314yf1 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC9314yf1.e();
            }
        }
        r();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0018  */
    public final boolean p(MenuItem menuItem, InterfaceC9314yf1 interfaceC9314yf1, int i) {
        boolean zExpandActionView;
        MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) menuItem;
        boolean zI = false;
        if (menuItemC5295jf1 == null || !menuItemC5295jf1.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = menuItemC5295jf1.p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(menuItemC5295jf1)) {
            MenuC3957ef1 menuC3957ef1 = menuItemC5295jf1.n;
            if (menuC3957ef1.e(menuC3957ef1, menuItemC5295jf1)) {
                zExpandActionView = true;
            } else {
                Intent intent = menuItemC5295jf1.g;
                if (intent != null) {
                    try {
                        menuC3957ef1.a.startActivity(intent);
                        zExpandActionView = true;
                    } catch (ActivityNotFoundException unused) {
                        zExpandActionView = false;
                    }
                }
                zExpandActionView = false;
            }
        } else {
            zExpandActionView = true;
        }
        if (menuItemC5295jf1.c()) {
            zExpandActionView |= menuItemC5295jf1.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (menuItemC5295jf1.hasSubMenu()) {
            if ((i & 4) == 0) {
                c(false);
            }
            if (!menuItemC5295jf1.hasSubMenu()) {
                SubMenuC3463co2 subMenuC3463co2 = new SubMenuC3463co2(this.a, this, menuItemC5295jf1);
                menuItemC5295jf1.o = subMenuC3463co2;
                subMenuC3463co2.setHeaderTitle(menuItemC5295jf1.e);
            }
            SubMenuC3463co2 subMenuC3463co3 = menuItemC5295jf1.o;
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.r;
            if (!copyOnWriteArrayList.isEmpty()) {
                zI = interfaceC9314yf1 != null ? interfaceC9314yf1.i(subMenuC3463co3) : false;
                for (WeakReference weakReference : copyOnWriteArrayList) {
                    InterfaceC9314yf1 interfaceC9314yf2 = (InterfaceC9314yf1) weakReference.get();
                    if (interfaceC9314yf2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zI) {
                        zI = interfaceC9314yf2.i(subMenuC3463co3);
                    }
                }
            }
            zExpandActionView |= zI;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return p(findItem(i), null, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        MenuItemC5295jf1 menuItemC5295jf1G = g(i, keyEvent);
        boolean zP = menuItemC5295jf1G != null ? p(menuItemC5295jf1G, null, i2) : false;
        if ((i2 & 2) != 0) {
            c(true);
        }
        return zP;
    }

    public final void q(int i, CharSequence charSequence, int i2, View view) {
        if (view != null) {
            this.l = null;
        } else {
            if (i > 0) {
                this.l = this.b.getText(i);
            } else if (charSequence != null) {
                this.l = charSequence;
            }
            if (i2 > 0) {
                IT.b(this.a, i2);
            }
        }
        o(false);
    }

    public final void r() {
        this.m = false;
        if (this.n) {
            this.n = false;
            o(this.o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((MenuItemC5295jf1) arrayList.get(i3)).b == i) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 >= 0) {
            int size2 = arrayList.size() - i3;
            while (true) {
                int i4 = i2 + 1;
                if (i2 >= size2 || ((MenuItemC5295jf1) arrayList.get(i3)).b != i) {
                    break;
                }
                if (i3 >= 0) {
                    ArrayList arrayList2 = this.f;
                    if (i3 < arrayList2.size()) {
                        arrayList2.remove(i3);
                    }
                }
                i2 = i4;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((MenuItemC5295jf1) arrayList.get(i2)).a == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i2);
            o(true);
        }
    }

    public final void s() {
        if (this.m) {
            return;
        }
        this.m = true;
        this.n = false;
        this.o = false;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList.get(i2);
            if (menuItemC5295jf1.b == i) {
                menuItemC5295jf1.x = (menuItemC5295jf1.x & (-5)) | (z2 ? 4 : 0);
                menuItemC5295jf1.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.t = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList.get(i2);
            if (menuItemC5295jf1.b == i) {
                menuItemC5295jf1.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) arrayList.get(i2);
            if (menuItemC5295jf1.b == i) {
                int i3 = menuItemC5295jf1.x;
                int i4 = (i3 & (-9)) | (z ? 0 : 8);
                menuItemC5295jf1.x = i4;
                if (i3 != i4) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return a(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.b.getString(i));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return a(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        MenuItemC5295jf1 menuItemC5295jf1A = a(i, i2, i3, charSequence);
        SubMenuC3463co2 subMenuC3463co2 = new SubMenuC3463co2(this.a, this, menuItemC5295jf1A);
        menuItemC5295jf1A.o = subMenuC3463co2;
        subMenuC3463co2.setHeaderTitle(menuItemC5295jf1A.e);
        return subMenuC3463co2;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return a(i, i2, i3, this.b.getString(i4));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.b.getString(i4));
    }
}
