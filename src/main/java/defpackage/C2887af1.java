package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: af1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2887af1 extends BaseAdapter {
    public final MenuC3957ef1 O;
    public int P = -1;
    public boolean Q;
    public final boolean R;
    public final LayoutInflater S;
    public final int T;

    public C2887af1(MenuC3957ef1 menuC3957ef1, LayoutInflater layoutInflater, boolean z, int i) {
        this.R = z;
        this.S = layoutInflater;
        this.O = menuC3957ef1;
        this.T = i;
        a();
    }

    public final void a() {
        MenuC3957ef1 menuC3957ef1 = this.O;
        MenuItemC5295jf1 menuItemC5295jf1 = menuC3957ef1.s;
        if (menuItemC5295jf1 != null) {
            menuC3957ef1.i();
            ArrayList arrayList = menuC3957ef1.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((MenuItemC5295jf1) arrayList.get(i)) == menuItemC5295jf1) {
                    this.P = i;
                    return;
                }
            }
        }
        this.P = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final MenuItemC5295jf1 getItem(int i) {
        ArrayList arrayListK;
        boolean z = this.R;
        MenuC3957ef1 menuC3957ef1 = this.O;
        if (z) {
            menuC3957ef1.i();
            arrayListK = menuC3957ef1.j;
        } else {
            arrayListK = menuC3957ef1.k();
        }
        int i2 = this.P;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (MenuItemC5295jf1) arrayListK.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListK;
        boolean z = this.R;
        MenuC3957ef1 menuC3957ef1 = this.O;
        if (z) {
            menuC3957ef1.i();
            arrayListK = menuC3957ef1.j;
        } else {
            arrayListK = menuC3957ef1.k();
        }
        return this.P < 0 ? arrayListK.size() : arrayListK.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.S.inflate(this.T, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.O.l() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        InterfaceC0128Bf1 interfaceC0128Bf1 = (InterfaceC0128Bf1) view;
        if (this.Q) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC0128Bf1.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
