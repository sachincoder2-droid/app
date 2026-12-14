package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.C2231Vl1;
import defpackage.InterfaceC3690df1;
import defpackage.MenuItemC5295jf1;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC3690df1, AdapterView.OnItemClickListener {
    public static final int[] O = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C2231Vl1 c2231Vl1R = C2231Vl1.r(context, attributeSet, O, R.attr.listViewStyle, 0);
        TypedArray typedArray = (TypedArray) c2231Vl1R.Q;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c2231Vl1R.k(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c2231Vl1R.k(1));
        }
        c2231Vl1R.v();
    }

    @Override // defpackage.InterfaceC3690df1
    public final boolean a(MenuItemC5295jf1 menuItemC5295jf1) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        throw null;
    }
}
