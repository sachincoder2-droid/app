package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: co2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC3463co2 extends MenuC3957ef1 implements SubMenu {
    public final MenuC3957ef1 v;
    public final MenuItemC5295jf1 w;

    public SubMenuC3463co2(Context context, MenuC3957ef1 menuC3957ef1, MenuItemC5295jf1 menuItemC5295jf1) {
        super(context);
        this.v = menuC3957ef1;
        this.w = menuItemC5295jf1;
    }

    @Override // defpackage.MenuC3957ef1
    public final boolean d(MenuItemC5295jf1 menuItemC5295jf1) {
        return this.v.d(menuItemC5295jf1);
    }

    @Override // defpackage.MenuC3957ef1
    public final boolean e(MenuC3957ef1 menuC3957ef1, MenuItem menuItem) {
        super.e(menuC3957ef1, menuItem);
        return this.v.e(menuC3957ef1, menuItem);
    }

    @Override // defpackage.MenuC3957ef1
    public final boolean f(MenuItemC5295jf1 menuItemC5295jf1) {
        return this.v.f(menuItemC5295jf1);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.w;
    }

    @Override // defpackage.MenuC3957ef1
    public final MenuC3957ef1 j() {
        return this.v.j();
    }

    @Override // defpackage.MenuC3957ef1
    public final boolean l() {
        return this.v.l();
    }

    @Override // defpackage.MenuC3957ef1
    public final boolean m() {
        return this.v.m();
    }

    @Override // defpackage.MenuC3957ef1
    public final boolean n() {
        return this.v.n();
    }

    @Override // defpackage.MenuC3957ef1, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.v.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.w.setIcon(drawable);
        return this;
    }

    @Override // defpackage.MenuC3957ef1, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.v.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        q(0, null, i, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        q(i, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.w.setIcon(i);
        return this;
    }
}
