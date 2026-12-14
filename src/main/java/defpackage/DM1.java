package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class DM1 {
    public final Map a;
    public final Map b;
    public final InterfaceC8554vp1 c;

    public /* synthetic */ DM1(HashMap map, HashMap map2, InterfaceC8554vp1 interfaceC8554vp1) {
        this.a = map;
        this.b = map2;
        this.c = interfaceC8554vp1;
    }

    public void a(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        Map map = this.a;
        CM1 cm1 = new CM1(byteArrayOutputStream, map, this.b, this.c);
        if (obj == null) {
            return;
        }
        InterfaceC8554vp1 interfaceC8554vp1 = (InterfaceC8554vp1) map.get(obj.getClass());
        if (interfaceC8554vp1 != null) {
            interfaceC8554vp1.a(obj, cm1);
        } else {
            throw new C60("No encoder for " + obj.getClass());
        }
    }

    public byte[] b(C5431k93 c5431k93) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Map map = this.a;
            WZ2 wz2 = new WZ2(byteArrayOutputStream, map, this.b, this.c);
            InterfaceC8554vp1 interfaceC8554vp1 = (InterfaceC8554vp1) map.get(C5431k93.class);
            if (interfaceC8554vp1 == null) {
                throw new C60("No encoder for ".concat(String.valueOf(C5431k93.class)));
            }
            interfaceC8554vp1.a(c5431k93, wz2);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
        }
    }

    public byte[] c(Wf3 wf3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Map map = this.a;
            Q43 q43 = new Q43(byteArrayOutputStream, map, this.b, this.c);
            InterfaceC8554vp1 interfaceC8554vp1 = (InterfaceC8554vp1) map.get(Wf3.class);
            if (interfaceC8554vp1 == null) {
                throw new C60("No encoder for ".concat(String.valueOf(Wf3.class)));
            }
            interfaceC8554vp1.a(wf3, q43);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
        }
    }
}
