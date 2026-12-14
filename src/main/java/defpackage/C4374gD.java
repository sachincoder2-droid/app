package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: gD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4374gD implements InterfaceC3992en0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Iterable b;

    public /* synthetic */ C4374gD(ArrayList arrayList, int i) {
        this.a = i;
        this.b = arrayList;
    }

    @Override // defpackage.InterfaceC3992en0
    public final Object a(Object obj) {
        switch (this.a) {
            case 0:
                return (EnumC4642hD) obj;
            case 1:
                String str = ((C8283uo2) obj).d;
                return str.length() == 0 ? "other" : str;
            default:
                C9238yN2 c9238yN2 = C9238yN2.a;
                return C9238yN2.R((JSONObject) obj);
        }
    }

    @Override // defpackage.InterfaceC3992en0
    public final Iterator b() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.b.iterator();
    }
}
