package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class YD1 extends AbstractC4710hU {
    public Object R;
    public Context S;
    public MayaAccessibilityService T;
    public Iterator U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ C2774aE1 X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YD1(C2774aE1 c2774aE1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.X = c2774aE1;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.c(null, this);
    }
}
