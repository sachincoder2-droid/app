package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class LM extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LM(Object obj, int i, Object obj2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, int i2) {
        super(1);
        this.P = i2;
        this.R = obj;
        this.Q = i;
        this.S = obj2;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        boolean z;
        int iA;
        Object value;
        UG2 ug2 = UG2.a;
        Object obj2 = this.U;
        int i = this.Q;
        Object obj3 = this.T;
        Object obj4 = this.S;
        Object obj5 = this.R;
        switch (this.P) {
            case 0:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                AbstractC4380gE1[] abstractC4380gE1Arr = (AbstractC4380gE1[]) obj5;
                int length = abstractC4380gE1Arr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    AbstractC4380gE1 abstractC4380gE1 = abstractC4380gE1Arr[i2];
                    int i4 = i3 + 1;
                    Object objI = abstractC4380gE1.i();
                    ZW1 zw1 = objI instanceof ZW1 ? (ZW1) objI : null;
                    EnumC8144uI0 layoutDirection = ((InterfaceC3145bd1) obj3).getLayoutDirection();
                    MM mm = (MM) obj4;
                    mm.getClass();
                    AbstractC6726p03 abstractC6726p03 = zw1 != null ? zw1.c : null;
                    if (abstractC6726p03 != null) {
                        iA = abstractC6726p03.a(i - abstractC4380gE1.O, layoutDirection);
                        z = false;
                    } else {
                        z = false;
                        iA = mm.b.a(0, i - abstractC4380gE1.O, layoutDirection);
                    }
                    AbstractC4112fE1.d(abstractC4112fE1, abstractC4380gE1, iA, ((int[]) obj2)[i3]);
                    i2++;
                    i3 = i4;
                }
                break;
            case 1:
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) obj;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj4;
                interfaceC6123mk1.setValue(interfaceC7876tI0);
                ((C8322uy1) obj3).i((int) (interfaceC7876tI0.S() >> 32));
                View rootView = ((View) obj5).getRootView();
                Rect rect = new Rect();
                rootView.getWindowVisibleDisplayFrame(rect);
                C6298nP1 c6298nP1I = Lf3.i(rect);
                InterfaceC7876tI0 interfaceC7876tI1 = (InterfaceC7876tI0) interfaceC6123mk1.getValue();
                ((C8322uy1) obj2).i(N80.c(i, c6298nP1I, interfaceC7876tI1 == null ? C6298nP1.e : Mf3.b(interfaceC7876tI1.g(0L), Mf3.d(interfaceC7876tI1.S()))));
                break;
            case 2:
                AbstractC4112fE1 abstractC4112fE2 = (AbstractC4112fE1) obj;
                C5398k30 c5398k30 = (C5398k30) obj5;
                IU0 iu0F = c5398k30.a.f();
                EnumC5666l30 enumC5666l30 = EnumC5666l30.O;
                float fD = iu0F.d(enumC5666l30);
                float f = -i;
                float f2 = AbstractC7203qm1.a;
                InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj3;
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue() || fD != f) {
                    if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                        interfaceC6123mk2.setValue(Boolean.TRUE);
                    }
                    C8054ty1 c8054ty1 = (C8054ty1) obj2;
                    c8054ty1.i(f);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(enumC5666l30, Float.valueOf(c8054ty1.h()));
                    linkedHashMap.put(EnumC5666l30.P, Float.valueOf(0.0f));
                    IU0 iu0 = new IU0(linkedHashMap);
                    C9274yW2 c9274yW2 = c5398k30.a;
                    boolean zIsNaN = Float.isNaN(((C8054ty1) c9274yW2.j).h());
                    RY ry = (RY) c9274yW2.h;
                    if (zIsNaN || (value = iu0.a(((C8054ty1) c9274yW2.j).h())) == null) {
                        value = ry.getValue();
                    }
                    c9274yW2.B(iu0, value);
                }
                List list = (List) obj4;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    AbstractC4112fE1.f(abstractC4112fE2, (AbstractC4380gE1) list.get(i5), 0, 0);
                }
                break;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("name", (String) obj5);
                jSONObject.put("op", (String) obj4);
                String str = (String) obj3;
                if (str.length() > 0) {
                    jSONObject.put("collection", str);
                }
                if (i > 0) {
                    jSONObject.put("limit", i);
                }
                String str2 = (String) obj2;
                if (str2.length() > 0) {
                    jSONObject.put("cursor", str2);
                }
                break;
        }
        return ug2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LM(String str, int i, String str2, String str3, String str4) {
        super(1);
        this.P = 3;
        this.R = str;
        this.S = str2;
        this.T = str3;
        this.Q = i;
        this.U = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LM(AbstractC4380gE1[] abstractC4380gE1Arr, MM mm, int i, InterfaceC3145bd1 interfaceC3145bd1, int[] iArr) {
        super(1);
        this.P = 0;
        this.R = abstractC4380gE1Arr;
        this.S = mm;
        this.Q = i;
        this.T = interfaceC3145bd1;
        this.U = iArr;
    }
}
