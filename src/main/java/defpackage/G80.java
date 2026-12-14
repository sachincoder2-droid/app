package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class G80 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G80(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72) {
        super(0);
        this.P = 1;
        this.Q = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.R = i;
        this.T = s72;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() throws JSONException {
        List listQ0;
        switch (this.P) {
            case 0:
                View rootView = ((View) this.S).getRootView();
                Rect rect = new Rect();
                rootView.getWindowVisibleDisplayFrame(rect);
                C6298nP1 c6298nP1I = Lf3.i(rect);
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) ((InterfaceC6123mk1) this.Q).getValue();
                ((C8322uy1) this.T).i(N80.c(this.R, c6298nP1I, interfaceC7876tI0 == null ? C6298nP1.e : Mf3.b(interfaceC7876tI0.g(0L), Mf3.d(interfaceC7876tI0.S()))));
                return UG2.a;
            case 1:
                ((InterfaceC6123mk1) this.Q).setValue(null);
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.S;
                List list = (List) interfaceC6123mk1.getValue();
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    if (i != this.R) {
                        arrayList.add(obj);
                    }
                    i = i2;
                }
                AbstractC5297jf3.d((S72) this.T, interfaceC6123mk1, arrayList);
                return UG2.a;
            case 2:
                ((InterfaceC6123mk1) this.Q).setValue(Boolean.TRUE);
                AbstractC5030if3.f((WU) this.S, null, 0, new C3232bx2((C9224yK0) this.T, this.R, null), 3);
                return UG2.a;
            default:
                C3197bp c3197bp = (C3197bp) this.S;
                AO2 ao2 = (AO2) this.Q;
                synchronized (ao2.C0) {
                    listQ0 = AbstractC6552oM.q0(ao2.C0);
                }
                byte[] bArrCopyOf = (byte[]) this.T;
                int i3 = this.R;
                C0109Ba2 c0109Ba2 = c3197bp.a;
                boolean z = true;
                if (c0109Ba2 != null && !c3197bp.b) {
                    if (i3 != bArrCopyOf.length) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
                    }
                    int i4 = 0;
                    for (byte[] bArr : AbstractC6552oM.m0(6, AbstractC6552oM.c0(Collections.singletonList(bArrCopyOf), listQ0))) {
                        int i5 = 0;
                        while (true) {
                            int i6 = i5 + 1;
                            if (i6 >= bArr.length) {
                            }
                            float[] fArr = c3197bp.c;
                            if (i4 >= fArr.length) {
                            }
                            fArr[i4] = ((bArr[i6] << 8) | (bArr[i5] & 255)) / 32768.0f;
                            i5 += 2;
                            i4++;
                            break;
                            break;
                        }
                    }
                    int i7 = i4 / 512;
                    if (i7 != 0) {
                        try {
                            Arrays.fill(c0109Ba2.b, 0.0f);
                            Arrays.fill(c0109Ba2.c, 0.0f);
                            for (int i8 = 0; i8 < i7; i8++) {
                                c3197bp.d[i8] = c0109Ba2.a(c3197bp.c, i8 * 512);
                            }
                            Float fU = AbstractC6552oM.U(AbstractC0450Ei.N(c3197bp.d, i7));
                            c3197bp.e = fU != null ? fU.floatValue() : 0.0f;
                            float[] fArr2 = c3197bp.d;
                            int iMin = Math.min(i7, fArr2.length);
                            int i9 = 0;
                            for (int i10 = 0; i10 < iMin; i10++) {
                                if (fArr2[i10] >= 0.4f) {
                                    i9++;
                                }
                            }
                            if (i9 < 2) {
                                z = false;
                            }
                        } catch (Throwable unused) {
                            c3197bp.b = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G80(View view, int i, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(0);
        this.P = 0;
        this.S = view;
        this.R = i;
        this.Q = interfaceC6123mk1;
        this.T = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G80(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(0);
        this.P = i2;
        this.S = obj;
        this.Q = obj2;
        this.T = obj3;
        this.R = i;
    }
}
