package defpackage;

import android.graphics.Rect;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OT2 extends AbstractC4710hU {
    public Object R;
    public MayaAccessibilityService S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Rect X;
    public Iterator Y;
    public boolean Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ QT2 b0;
    public int c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OT2(QT2 qt2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.b0 = qt2;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.a0 = obj;
        this.c0 |= Integer.MIN_VALUE;
        return this.b0.j(null, null, false, this);
    }
}
