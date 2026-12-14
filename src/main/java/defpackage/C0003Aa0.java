package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: Aa0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0003Aa0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0003Aa0(BU0 bu0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C8322uy1 c8322uy1, Context context, String str, String str2, List list) {
        super(1);
        this.V = list;
        this.Q = str;
        this.W = str2;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.X = bu0;
        this.Y = interfaceC6123mk4;
        this.Z = c8322uy1;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                int iOrdinal = ((EnumC7943tZ) obj).ordinal();
                if (iOrdinal == 0) {
                    AbstractC0419Ea0.d(this.Q, (VQ0) this.X, (InterfaceC6123mk1) this.S, this.R, this.T, (WU) this.Y, (Context) this.V, "credential");
                } else if (iOrdinal == 2) {
                    this.Z.setValue(AbstractC8765wc3.h(this.U, R.string.settings_safety_lock_refused, new Object[0]));
                    if (((Long) this.T.getValue()) == null && ((C0835Ia0) this.W).a.getBoolean("intruder_photos", true)) {
                        AbstractC5030if3.f((WU) this.Y, AbstractC5651l00.b, 0, new C9556za0((Context) this.V, this.Q, (VQ0) this.X, ((VQ0) this.X).f, this.T, null), 2);
                    }
                } else if (iOrdinal == 3) {
                    this.Z.setValue(AbstractC8765wc3.h(this.U, R.string.settings_safety_lock_unavailable, new Object[0]));
                }
                break;
            default:
                C5201jJ0 c5201jJ0 = (C5201jJ0) obj;
                C3836eC1 c3836eC1 = C3836eC1.h0;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) ((InterfaceC2232Vl2) this.Y);
                String str = this.Q;
                List list = (List) this.V;
                String str2 = (String) this.W;
                C5201jJ0.i(c5201jJ0, c3836eC1, new JN(new C3534d5((BU0) this.X, this.R, interfaceC6123mk1, this.T, interfaceC6123mk2, (C8322uy1) this.Z, this.U, str, str2, list), true, 1761699134));
                List list2 = (List) this.V;
                if (list2 != null) {
                    c5201jJ0.j(list2.size(), new ZW0(16, list2), new ZW0(17, list2), new JN(new C4557gu1(1, list2), true, 699646206));
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0003Aa0(Context context, C0835Ia0 c0835Ia0, VQ0 vq0, WU wu, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, Context context2, InterfaceC6123mk1 interfaceC6123mk4) {
        super(1);
        this.U = context;
        this.W = c0835Ia0;
        this.X = vq0;
        this.Y = wu;
        this.Q = str;
        this.S = interfaceC6123mk1;
        this.R = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.V = context2;
        this.Z = interfaceC6123mk4;
    }
}
