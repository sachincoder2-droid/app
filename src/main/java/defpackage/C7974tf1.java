package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: renamed from: tf1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7974tf1 extends A30 {
    public final int d0;
    public final int e0;
    public InterfaceC5028if1 f0;
    public MenuItemC5295jf1 g0;

    public C7974tf1(Context context, boolean z) {
        super(context, z);
        if (1 == AbstractC7706sf1.a(context.getResources().getConfiguration())) {
            this.d0 = 21;
            this.e0 = 22;
        } else {
            this.d0 = 22;
            this.e0 = 21;
        }
    }

    @Override // defpackage.A30, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C2887af1 c2887af1;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.f0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c2887af1 = (C2887af1) headerViewListAdapter.getWrappedAdapter();
            } else {
                c2887af1 = (C2887af1) adapter;
                headersCount = 0;
            }
            MenuItemC5295jf1 item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= c2887af1.getCount()) ? null : c2887af1.getItem(i);
            MenuItemC5295jf1 menuItemC5295jf1 = this.g0;
            if (menuItemC5295jf1 != item) {
                MenuC3957ef1 menuC3957ef1 = c2887af1.O;
                if (menuItemC5295jf1 != null) {
                    this.f0.q(menuC3957ef1, menuItemC5295jf1);
                }
                this.g0 = item;
                if (item != null) {
                    this.f0.r(menuC3957ef1, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.d0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.e0) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C2887af1) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C2887af1) adapter).O.c(false);
        return true;
    }

    public void setHoverListener(InterfaceC5028if1 interfaceC5028if1) {
        this.f0 = interfaceC5028if1;
    }

    @Override // defpackage.A30, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
