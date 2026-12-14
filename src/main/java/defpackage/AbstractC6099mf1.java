package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: mf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6099mf1 implements InterfaceC8218ua2, InterfaceC9314yf1, AdapterView.OnItemClickListener {
    public Rect O;

    public static int m(ListAdapter listAdapter, Context context, int i) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    public static boolean u(MenuC3957ef1 menuC3957ef1) {
        int size = menuC3957ef1.f.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menuC3957ef1.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean b(MenuItemC5295jf1 menuItemC5295jf1) {
        return false;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final boolean d(MenuItemC5295jf1 menuItemC5295jf1) {
        return false;
    }

    @Override // defpackage.InterfaceC9314yf1
    public final void h(Context context, MenuC3957ef1 menuC3957ef1) {
    }

    public abstract void l(MenuC3957ef1 menuC3957ef1);

    public abstract void n(View view);

    public abstract void o(boolean z);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C2887af1) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C2887af1) listAdapter).O.p((MenuItem) listAdapter.getItem(i), this, (this instanceof WC) ^ true ? 0 : 4);
    }

    public abstract void p(int i);

    public abstract void q(int i);

    public abstract void r(PopupWindow.OnDismissListener onDismissListener);

    public abstract void s(boolean z);

    public abstract void t(int i);
}
