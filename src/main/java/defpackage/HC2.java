package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class HC2 implements InterfaceC9314yf1 {
    public MenuC3957ef1 O;
    public MenuItemC5295jf1 P;
    public final /* synthetic */ Toolbar Q;

    public HC2(Toolbar toolbar) {
        this.Q = toolbar;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean b(MenuItemC5295jf1 menuItemC5295jf1) {
        Toolbar toolbar = this.Q;
        KeyEvent.Callback callback = toolbar.W;
        if (callback instanceof InterfaceC6016mM) {
            SearchView searchView = (SearchView) ((InterfaceC6016mM) callback);
            SearchView.SearchAutoComplete searchAutoComplete = searchView.g0;
            searchAutoComplete.setText("");
            searchAutoComplete.setSelection(searchAutoComplete.length());
            searchView.M0 = "";
            searchView.clearFocus();
            searchView.u(true);
            searchAutoComplete.setImeOptions(searchView.O0);
            searchView.N0 = false;
        }
        toolbar.removeView(toolbar.W);
        toolbar.removeView(toolbar.V);
        toolbar.W = null;
        ArrayList arrayList = toolbar.v0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.P = null;
        toolbar.requestLayout();
        menuItemC5295jf1.B = false;
        menuItemC5295jf1.n.o(false);
        toolbar.s();
        return true;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean d(MenuItemC5295jf1 menuItemC5295jf1) {
        Toolbar toolbar = this.Q;
        toolbar.c();
        ViewParent parent = toolbar.V.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.V);
            }
            toolbar.addView(toolbar.V);
        }
        View view = menuItemC5295jf1.z;
        if (view == null) {
            view = null;
        }
        toolbar.W = view;
        this.P = menuItemC5295jf1;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.W);
            }
            IC2 ic2G = Toolbar.g();
            ic2G.a = (toolbar.e0 & 112) | 8388611;
            ic2G.b = 2;
            toolbar.W.setLayoutParams(ic2G);
            toolbar.addView(toolbar.W);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((IC2) childAt.getLayoutParams()).b != 2 && childAt != toolbar.O) {
                toolbar.removeViewAt(childCount);
                toolbar.v0.add(childAt);
            }
        }
        toolbar.requestLayout();
        menuItemC5295jf1.B = true;
        menuItemC5295jf1.n.o(false);
        KeyEvent.Callback callback = toolbar.W;
        if (callback instanceof InterfaceC6016mM) {
            SearchView searchView = (SearchView) ((InterfaceC6016mM) callback);
            if (!searchView.N0) {
                searchView.N0 = true;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.g0;
                int imeOptions = searchAutoComplete.getImeOptions();
                searchView.O0 = imeOptions;
                searchAutoComplete.setImeOptions(imeOptions | 33554432);
                searchAutoComplete.setText("");
                searchView.setIconified(false);
            }
        }
        toolbar.s();
        return true;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void e() {
        if (this.P != null) {
            MenuC3957ef1 menuC3957ef1 = this.O;
            if (menuC3957ef1 != null) {
                int size = menuC3957ef1.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.O.getItem(i) == this.P) {
                        return;
                    }
                }
            }
            b(this.P);
        }
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void g(MenuC3957ef1 menuC3957ef1, boolean z) {
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void h(Context context, MenuC3957ef1 menuC3957ef1) {
        MenuItemC5295jf1 menuItemC5295jf1;
        MenuC3957ef1 menuC3957ef2 = this.O;
        if (menuC3957ef2 != null && (menuItemC5295jf1 = this.P) != null) {
            menuC3957ef2.d(menuItemC5295jf1);
        }
        this.O = menuC3957ef1;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean i(SubMenuC3463co2 subMenuC3463co2) {
        return false;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean j() {
        return false;
    }
}
