package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5062in {
    public int a;
    public Object b;

    public /* synthetic */ C5062in(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public static C5062in b(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f2;
        int i2;
        Shader radialGradient;
        Shader.TileMode tileMode;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = HM.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new C5062in(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayL = AbstractC6622oc3.l(resources, theme, attributeSetAsAttributeSet, IN1.d);
        float f3 = !AbstractC6622oc3.j(xml, "startX") ? 0.0f : typedArrayL.getFloat(8, 0.0f);
        float f4 = !AbstractC6622oc3.j(xml, "startY") ? 0.0f : typedArrayL.getFloat(9, 0.0f);
        float f5 = !AbstractC6622oc3.j(xml, "endX") ? 0.0f : typedArrayL.getFloat(10, 0.0f);
        float f6 = !AbstractC6622oc3.j(xml, "endY") ? 0.0f : typedArrayL.getFloat(11, 0.0f);
        float f7 = !AbstractC6622oc3.j(xml, "centerX") ? 0.0f : typedArrayL.getFloat(3, 0.0f);
        float f8 = !AbstractC6622oc3.j(xml, "centerY") ? 0.0f : typedArrayL.getFloat(4, 0.0f);
        int i3 = !AbstractC6622oc3.j(xml, "type") ? 0 : typedArrayL.getInt(2, 0);
        int color = !AbstractC6622oc3.j(xml, "startColor") ? 0 : typedArrayL.getColor(0, 0);
        boolean zJ = AbstractC6622oc3.j(xml, "centerColor");
        int color2 = !AbstractC6622oc3.j(xml, "centerColor") ? 0 : typedArrayL.getColor(7, 0);
        int color3 = !AbstractC6622oc3.j(xml, "endColor") ? 0 : typedArrayL.getColor(1, 0);
        int i4 = !AbstractC6622oc3.j(xml, "tileMode") ? 0 : typedArrayL.getInt(6, 0);
        float f9 = !AbstractC6622oc3.j(xml, "gradientRadius") ? 0.0f : typedArrayL.getFloat(5, 0.0f);
        typedArrayL.recycle();
        int depth = xml.getDepth() + 1;
        float f10 = f9;
        ArrayList arrayList = new ArrayList(20);
        float f11 = f6;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f5;
            if (next2 == 1) {
                f2 = f4;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f4;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayL2 = AbstractC6622oc3.l(resources, theme, attributeSetAsAttributeSet, IN1.e);
                boolean zHasValue = typedArrayL2.hasValue(0);
                boolean zHasValue2 = typedArrayL2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayL2.getColor(0, 0);
                float f12 = typedArrayL2.getFloat(1, 0.0f);
                typedArrayL2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f12));
            }
            f5 = f;
            f4 = f2;
        }
        YJ1 yj1 = arrayList2.size() > 0 ? new YJ1(arrayList2, arrayList) : null;
        if (yj1 == null) {
            yj1 = zJ ? new YJ1(color, color2, color3) : new YJ1(color, color3);
        }
        if (i3 == 1) {
            float f13 = f7;
            float f14 = f8;
            i2 = 0;
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            if (i4 != 1) {
                tileMode = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f13, f14, f10, (int[]) yj1.P, (float[]) yj1.Q, tileMode);
        } else if (i3 != 2) {
            if (i4 != 1) {
                tileMode2 = i4 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode2 = Shader.TileMode.REPEAT;
            }
            Shader.TileMode tileMode3 = tileMode2;
            i2 = 0;
            radialGradient = new LinearGradient(f3, f2, f, f11, (int[]) yj1.P, (float[]) yj1.Q, tileMode3);
        } else {
            i2 = 0;
            radialGradient = new SweepGradient(f7, f8, (int[]) yj1.P, (float[]) yj1.Q);
        }
        return new C5062in(radialGradient, null, i2);
    }

    public CG0 a(int i, Float f) {
        CG0 cg0 = new CG0(f, AbstractC6207n40.d);
        cg0.c = 0;
        ((C1495Oj1) this.b).i(i, cg0);
        return cg0;
    }

    public synchronized List c(String str) {
        int iLastIndexOf;
        int i = -1;
        synchronized (this) {
            try {
                if (str.length() == 0) {
                    return Q50.O;
                }
                ((StringBuilder) this.b).append(str);
                ArrayList arrayList = new ArrayList();
                int length = ((StringBuilder) this.b).length() - 1;
                if (length >= 0) {
                    while (true) {
                        int i2 = length - 1;
                        if (AbstractC6133mn.b.contains(Character.valueOf(((StringBuilder) this.b).charAt(length)))) {
                            i = length + 1;
                            break;
                        }
                        if (i2 < 0) {
                            break;
                        }
                        length = i2;
                    }
                }
                if (i > 0) {
                    String strSubstring = ((StringBuilder) this.b).substring(0, i);
                    ((StringBuilder) this.b).delete(0, i);
                    Iterator it = AbstractC6133mn.b(strSubstring).iterator();
                    while (it.hasNext()) {
                        C5329jn c5329jnE = AbstractC6133mn.e((String) it.next());
                        if (c5329jnE != null) {
                            arrayList.add(c5329jnE);
                        }
                    }
                }
                Set set = AbstractC6133mn.a;
                if (((List) AbstractC6133mn.l(((StringBuilder) this.b).toString()).O).size() > this.a && (iLastIndexOf = ((StringBuilder) this.b).lastIndexOf(" ")) > 0) {
                    String strSubstring2 = ((StringBuilder) this.b).substring(0, iLastIndexOf);
                    ((StringBuilder) this.b).delete(0, iLastIndexOf);
                    C5329jn c5329jnE2 = AbstractC6133mn.e(strSubstring2);
                    if (c5329jnE2 != null) {
                        arrayList.add(c5329jnE2);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized ArrayList d() {
        ArrayList arrayList;
        String string = ((StringBuilder) this.b).toString();
        ((StringBuilder) this.b).setLength(0);
        ArrayList arrayListB = AbstractC6133mn.b(string);
        arrayList = new ArrayList();
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            C5329jn c5329jnE = AbstractC6133mn.e((String) it.next());
            if (c5329jnE != null) {
                arrayList.add(c5329jnE);
            }
        }
        return arrayList;
    }

    public /* synthetic */ C5062in(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }

    public C5062in(VQ vq, int i) {
        Je3.h(vq);
        this.b = vq;
        this.a = i;
    }

    public C5062in(Shader shader, ColorStateList colorStateList, int i) {
        this.b = shader;
        this.a = i;
    }

    public C5062in(int i) {
        switch (i) {
            case 1:
                C6409np[] c6409npArr = new C6409np[6];
                for (int i2 = 0; i2 < 6; i2++) {
                    c6409npArr[i2] = new C6409np();
                }
                this.b = c6409npArr;
                break;
            case 3:
                this.b = new Object();
                this.a = 0;
                break;
            case 6:
                this.a = 300;
                C1495Oj1 c1495Oj1 = VB0.a;
                this.b = new C1495Oj1();
                break;
            default:
                this.a = 12;
                this.b = new StringBuilder();
                break;
        }
    }
}
