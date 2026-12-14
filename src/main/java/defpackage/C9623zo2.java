package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: zo2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9623zo2 {
    public CharSequence A;
    public final /* synthetic */ C0061Ao2 D;
    public final Menu a;
    public boolean h;
    public int i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public CharSequence z;
    public ColorStateList B = null;
    public PorterDuff.Mode C = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public C9623zo2(C0061Ao2 c0061Ao2, Menu menu) {
        this.D = c0061Ao2;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.D.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i = this.v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.y;
        C0061Ao2 c0061Ao2 = this.D;
        if (str != null) {
            if (c0061Ao2.c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c0061Ao2.d == null) {
                c0061Ao2.d = C0061Ao2.a(c0061Ao2.c);
            }
            Object obj = c0061Ao2.d;
            String str2 = this.y;
            MenuItemOnMenuItemClickListenerC9087xo2 menuItemOnMenuItemClickListenerC9087xo2 = new MenuItemOnMenuItemClickListenerC9087xo2();
            menuItemOnMenuItemClickListenerC9087xo2.a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC9087xo2.b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC9087xo2.c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC9087xo2);
            } catch (Exception e) {
                StringBuilder sbB = AbstractC2868ab2.b("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbB.append(cls.getName());
                InflateException inflateException = new InflateException(sbB.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2 && (menuItem instanceof MenuItemC5295jf1)) {
            MenuItemC5295jf1 menuItemC5295jf1 = (MenuItemC5295jf1) menuItem;
            menuItemC5295jf1.x = (menuItemC5295jf1.x & (-5)) | 4;
        }
        String str3 = this.x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, C0061Ao2.e, c0061Ao2.a));
            z = true;
        }
        int i2 = this.w;
        if (i2 > 0 && !z) {
            menuItem.setActionView(i2);
        }
        CharSequence charSequence = this.z;
        boolean z2 = menuItem instanceof MenuItemC5295jf1;
        if (z2) {
            ((MenuItemC5295jf1) menuItem).e(charSequence);
        } else {
            AbstractC4761hf1.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.A;
        if (z2) {
            ((MenuItemC5295jf1) menuItem).g(charSequence2);
        } else {
            AbstractC4761hf1.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i3 = this.o;
        if (z2) {
            ((MenuItemC5295jf1) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            AbstractC4761hf1.g(menuItem, c, i3);
        }
        char c2 = this.p;
        int i4 = this.q;
        if (z2) {
            ((MenuItemC5295jf1) menuItem).setNumericShortcut(c2, i4);
        } else {
            AbstractC4761hf1.k(menuItem, c2, i4);
        }
        PorterDuff.Mode mode = this.C;
        if (mode != null) {
            if (z2) {
                ((MenuItemC5295jf1) menuItem).setIconTintMode(mode);
            } else {
                AbstractC4761hf1.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.B;
        if (colorStateList != null) {
            if (z2) {
                ((MenuItemC5295jf1) menuItem).setIconTintList(colorStateList);
            } else {
                AbstractC4761hf1.i(menuItem, colorStateList);
            }
        }
    }
}
