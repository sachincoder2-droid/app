package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ZV1 extends ViewGroup {
    public final int O;
    public final ArrayList P;
    public final ArrayList Q;
    public final RA0 R;
    public int S;

    public ZV1(Context context) {
        super(context);
        this.O = 5;
        ArrayList arrayList = new ArrayList();
        this.P = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.Q = arrayList2;
        this.R = new RA0(16);
        setClipChildren(false);
        C3114bW1 c3114bW1 = new C3114bW1(context);
        addView(c3114bW1);
        arrayList.add(c3114bW1);
        arrayList2.add(c3114bW1);
        this.S = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final C3114bW1 a(InterfaceC2846aW1 interfaceC2846aW1) {
        RA0 ra0 = this.R;
        C3114bW1 c3114bW1 = (C3114bW1) ((LinkedHashMap) ra0.P).get(interfaceC2846aW1);
        if (c3114bW1 != null) {
            return c3114bW1;
        }
        ArrayList arrayList = this.Q;
        C3114bW1 c3114bW2 = (C3114bW1) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) ra0.P;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ra0.Q;
        if (c3114bW2 == null) {
            int i = this.S;
            ArrayList arrayList2 = this.P;
            if (i > AbstractC6820pM.f(arrayList2)) {
                c3114bW2 = new C3114bW1(getContext());
                addView(c3114bW2);
                arrayList2.add(c3114bW2);
            } else {
                c3114bW2 = (C3114bW1) arrayList2.get(this.S);
                InterfaceC2846aW1 interfaceC2846aW2 = (InterfaceC2846aW1) linkedHashMap2.get(c3114bW2);
                if (interfaceC2846aW2 != null) {
                    interfaceC2846aW2.p0();
                    C3114bW1 c3114bW3 = (C3114bW1) linkedHashMap.get(interfaceC2846aW2);
                    if (c3114bW3 != null) {
                    }
                    linkedHashMap.remove(interfaceC2846aW2);
                    c3114bW2.c();
                }
            }
            int i2 = this.S;
            if (i2 < this.O - 1) {
                this.S = i2 + 1;
            } else {
                this.S = 0;
            }
        }
        linkedHashMap.put(interfaceC2846aW1, c3114bW2);
        linkedHashMap2.put(c3114bW2, interfaceC2846aW1);
        return c3114bW2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
