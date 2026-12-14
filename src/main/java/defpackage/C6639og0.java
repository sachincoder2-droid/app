package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: og0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6639og0 {
    public static final C6639og0 a = new C6639og0();
    public static final C2544Yl2 b;
    public static final ZN1 c;
    public static final C3639dU d;
    public static volatile C2020Tk2 e;
    public static volatile C3426cg0 f;
    public static final ArrayList g;
    public static final Object h;

    static {
        C2544Yl2 c2544Yl2A = U63.a(C5299jg0.a);
        b = c2544Yl2A;
        c = new ZN1(c2544Yl2A);
        d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.a));
        g = new ArrayList();
        h = new Object();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0559 */
    /* JADX WARN: Can't wrap try/catch for region: R(10:379|151|(7:154|155|375|156|(2:158|400)(1:401)|159|152)|399|164|(5:167|(1:169)(1:170)|(3:403|172|406)(1:405)|404|165)|402|173|360|174) */
    /* JADX WARN: Can't wrap try/catch for region: R(10:383|235|(7:237|366|238|(14:395|240|241|391|242|389|243|244|267|272|(1:274)|275|(3:277|349|278)|(1:280))(2:256|257)|248|373|261)(1:266)|258|267|272|(1:274)|275|(3:277|349|278)|(1:280)) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:395|240|241|391|242|389|243|244|267|272|(1:274)|275|(3:277|349|278)|(1:280)) */
    /* JADX WARN: Can't wrap try/catch for region: R(17:129|(2:131|(2:136|416))(1:137)|138|(2:140|(9:142|(0)(1:145)|186|(5:188|(1:190)(8:353|191|(6:357|193|(1:195)(1:196)|197|198|199)(1:210)|211|213|(1:215)|216|(1:218)(1:219))|(1:221)(2:222|(8:224|387|225|229|(1:231)|232|(1:234)(10:383|235|(7:237|366|238|(14:395|240|241|391|242|389|243|244|267|272|(1:274)|275|(3:277|349|278)|(1:280))(2:256|257)|248|373|261)(1:266)|258|267|272|(1:274)|275|(3:277|349|278)|(1:280))|281)(9:282|354|283|(8:359|285|364|286|287|288|289|290)(1:307)|308|311|(1:313)|314|(1:316)))|317|(1:324)(2:319|(1:321)(1:323)))(1:325)|322|326|(1:328)|329|(2:331|417)(1:332))(1:146))(1:147)|370|148|(1:150)(10:379|151|(7:154|155|375|156|(2:158|400)(1:401)|159|152)|399|164|(5:167|(1:169)(1:170)|(3:403|172|406)(1:405)|404|165)|402|173|360|174)|182|(1:184)|185|186|(5:188|(1:190)(8:353|191|(6:357|193|(1:195)(1:196)|197|198|199)(1:210)|211|213|(1:215)|216|(1:218)(1:219))|(1:221)(2:222|(8:224|387|225|229|(1:231)|232|(1:234)(10:383|235|(7:237|366|238|(14:395|240|241|391|242|389|243|244|267|272|(1:274)|275|(3:277|349|278)|(1:280))(2:256|257)|248|373|261)(1:266)|258|267|272|(1:274)|275|(3:277|349|278)|(1:280))|281)(9:282|354|283|(8:359|285|364|286|287|288|289|290)(1:307)|308|311|(1:313)|314|(1:316)))|317|(1:324)(2:319|(1:321)(1:323)))(1:325)|322|326|(1:328)|329|(2:331|417)(1:332)) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:277|349|278) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:224|387|225|229|(1:231)|232|(1:234)(10:383|235|(7:237|366|238|(14:395|240|241|391|242|389|243|244|267|272|(1:274)|275|(3:277|349|278)|(1:280))(2:256|257)|248|373|261)(1:266)|258|267|272|(1:274)|275|(3:277|349|278)|(1:280))|281) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:353|191|(6:357|193|(1:195)(1:196)|197|198|199)(1:210)|211|213|(1:215)|216|(1:218)(1:219)) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:282|354|283|(8:359|285|364|286|287|288|289|290)(1:307)|308|311|(1:313)|314|(1:316)) */
    /* JADX WARN: Code duplicated, block: B:120:0x032f  */
    /* JADX WARN: Code duplicated, block: B:122:0x033b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0349  */
    /* JADX WARN: Code duplicated, block: B:184:0x0441  */
    /* JADX WARN: Code duplicated, block: B:188:0x045e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0470  */
    /* JADX WARN: Code duplicated, block: B:195:0x049c  */
    /* JADX WARN: Code duplicated, block: B:196:0x049e  */
    /* JADX WARN: Code duplicated, block: B:210:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:215:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:218:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:219:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:221:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:222:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:224:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:231:0x0520  */
    /* JADX WARN: Code duplicated, block: B:234:0x0526  */
    /* JADX WARN: Code duplicated, block: B:237:0x0532  */
    /* JADX WARN: Code duplicated, block: B:256:0x0567  */
    /* JADX WARN: Code duplicated, block: B:266:0x057b  */
    /* JADX WARN: Code duplicated, block: B:274:0x0596  */
    /* JADX WARN: Code duplicated, block: B:277:0x059f  */
    /* JADX WARN: Code duplicated, block: B:280:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:282:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:307:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:313:0x0612  */
    /* JADX WARN: Code duplicated, block: B:316:0x061b  */
    /* JADX WARN: Code duplicated, block: B:319:0x0623  */
    /* JADX WARN: Code duplicated, block: B:321:0x0626  */
    /* JADX WARN: Code duplicated, block: B:323:0x062b  */
    /* JADX WARN: Code duplicated, block: B:324:0x0631  */
    /* JADX WARN: Code duplicated, block: B:325:0x063a  */
    /* JADX WARN: Code duplicated, block: B:328:0x0689  */
    /* JADX WARN: Code duplicated, block: B:331:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:332:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:335:0x0708  */
    /* JADX WARN: Code duplicated, block: B:337:0x070d  */
    /* JADX WARN: Code duplicated, block: B:353:0x047e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0496 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x05ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x052c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x053a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x042d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0433, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0434, code lost:
    
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0436, code lost:
    
        r0 = new defpackage.NU1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x04a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x04b8, code lost:
    
        r13 = new defpackage.NU1(r0);
        r29 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0514, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0515, code lost:
    
        r0 = new defpackage.NU1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0557, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0585, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x0586, code lost:
    
        r28 = r4;
        r29 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x058a, code lost:
    
        r0 = new defpackage.NU1(r0);
        r29 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x05ea, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0606, code lost:
    
        r0 = new defpackage.NU1(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v124, types: [android.content.ContentValues] */
    /* JADX WARN: Type inference failed for: r0v164 */
    /* JADX WARN: Type inference failed for: r0v165 */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v61 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [Q50] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v38, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r14v14, types: [java.util.HashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v2, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v3, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5 */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r24v7 */
    /* JADX WARN: Type inference failed for: r24v8 */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r29v10 */
    /* JADX WARN: Type inference failed for: r29v11 */
    /* JADX WARN: Type inference failed for: r29v12 */
    /* JADX WARN: Type inference failed for: r29v13 */
    /* JADX WARN: Type inference failed for: r29v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v15 */
    /* JADX WARN: Type inference failed for: r29v16 */
    /* JADX WARN: Type inference failed for: r29v17 */
    /* JADX WARN: Type inference failed for: r29v18 */
    /* JADX WARN: Type inference failed for: r29v19 */
    /* JADX WARN: Type inference failed for: r29v21 */
    /* JADX WARN: Type inference failed for: r29v23 */
    /* JADX WARN: Type inference failed for: r29v24 */
    /* JADX WARN: Type inference failed for: r29v25 */
    /* JADX WARN: Type inference failed for: r29v26 */
    /* JADX WARN: Type inference failed for: r29v27 */
    /* JADX WARN: Type inference failed for: r29v28 */
    /* JADX WARN: Type inference failed for: r29v30 */
    /* JADX WARN: Type inference failed for: r29v31 */
    /* JADX WARN: Type inference failed for: r29v32 */
    /* JADX WARN: Type inference failed for: r29v33 */
    /* JADX WARN: Type inference failed for: r29v34 */
    /* JADX WARN: Type inference failed for: r29v35 */
    /* JADX WARN: Type inference failed for: r29v36 */
    /* JADX WARN: Type inference failed for: r29v37 */
    /* JADX WARN: Type inference failed for: r29v38 */
    /* JADX WARN: Type inference failed for: r29v39 */
    /* JADX WARN: Type inference failed for: r29v40 */
    /* JADX WARN: Type inference failed for: r29v41 */
    /* JADX WARN: Type inference failed for: r29v42 */
    /* JADX WARN: Type inference failed for: r29v43 */
    /* JADX WARN: Type inference failed for: r29v44 */
    /* JADX WARN: Type inference failed for: r29v45 */
    /* JADX WARN: Type inference failed for: r29v46 */
    /* JADX WARN: Type inference failed for: r29v47 */
    /* JADX WARN: Type inference failed for: r29v48 */
    /* JADX WARN: Type inference failed for: r29v49 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v4 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.util.HashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:332:0x06cf -> B:333:0x06da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(android.content.Context r41, defpackage.C3426cg0 r42, defpackage.InterfaceC4174fU r43) {
        /*
            Method dump skipped, instruction units count: 1909
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6639og0.a(android.content.Context, cg0, fU):java.lang.Object");
    }

    public static void b(InterfaceC5835lg0 interfaceC5835lg0) {
        List listQ0;
        synchronized (h) {
            ArrayList arrayList = g;
            listQ0 = AbstractC6552oM.q0(arrayList);
            arrayList.clear();
        }
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            ((InterfaceC0139Bi0) it.next()).k(interfaceC5835lg0);
        }
    }

    public static final C5032ig0 c(C3426cg0 c3426cg0, C5230jQ1 c5230jQ1, C5230jQ1 c5230jQ2, C5230jQ1 c5230jQ3, C5230jQ1 c5230jQ4, int i) {
        C5032ig0 c5032ig0 = new C5032ig0(c3426cg0, i, c5230jQ1.O, c5230jQ2.O, c5230jQ3.O, c5230jQ4.O);
        C2544Yl2 c2544Yl2 = b;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c5032ig0);
        return c5032ig0;
    }

    public static void d(Context context, C2634Zi0 c2634Zi0) {
        File file = new File(context.getApplicationContext().getFilesDir(), "faces/folder_index.json");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        Bb3.o(file, AbstractC3399ca3.d(c2634Zi0));
    }

    public static InterfaceC4497gg0 e(Context context, C3426cg0 c3426cg0, InterfaceC0139Bi0 interfaceC0139Bi0) {
        Context applicationContext = context.getApplicationContext();
        synchronized (h) {
            C2020Tk2 c2020Tk2 = e;
            if (c2020Tk2 == null || !c2020Tk2.c()) {
                g.add(interfaceC0139Bi0);
                f = c3426cg0;
                C2544Yl2 c2544Yl2 = b;
                C5567kg0 c5567kg0 = new C5567kg0(c3426cg0, 0, 0, 0, 0);
                c2544Yl2.getClass();
                c2544Yl2.j(null, c5567kg0);
                e = AbstractC5030if3.f(d, null, 0, new C6371ng0(applicationContext, c3426cg0, null), 3);
                return C4229fg0.a;
            }
            C3426cg0 c3426cg1 = f;
            if (c3426cg1 != null && c3426cg1.a.a == c3426cg0.a.a && AbstractC2894ag3.b(c3426cg1.b, c3426cg0.b)) {
                g.add(interfaceC0139Bi0);
                return C3961eg0.a;
            }
            Object value = b.getValue();
            C5567kg0 c5567kg1 = value instanceof C5567kg0 ? (C5567kg0) value : null;
            if (c5567kg1 == null) {
                c5567kg1 = new C5567kg0(c3426cg1 == null ? c3426cg0 : c3426cg1, 0, 0, 0, 0);
            }
            return new C3694dg0(c5567kg1);
        }
    }
}
