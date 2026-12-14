package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: kg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5570kg3 {
    public static C7588sD0 a(float f, float f2, float f3) {
        int i;
        int[] iArr;
        float[] fArr;
        float[] fArr2;
        int[] iArr2;
        int[] iArr3;
        int i2;
        float[] fArr3;
        int i3;
        C7588sD0 c7588sD0 = new C7588sD0(f, f2, f3);
        XW2 xw2A = AbstractC9048xf3.a(20261206);
        int i4 = c7588sD0.k;
        float[] fArr4 = new float[i4];
        float[] fArr5 = new float[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[i4];
        float[] fArr6 = new float[i4];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            float f4 = 0.5f;
            i = 6;
            if (i5 >= 6) {
                break;
            }
            int i7 = C7588sD0.Q[i5];
            float fD = xw2A.d() * 2.0f * 3.1415927f;
            int i8 = 0;
            while (i8 < i7) {
                float fD2 = (((((xw2A.d() - f4) * 0.7f) + i8) / i7) * 2.0f * 3.1415927f) + fD;
                float fD3 = ((xw2A.d() - f4) * 0.16f) + 1.0f;
                double d = fD2;
                XW2 xw2 = xw2A;
                int i9 = i4;
                fArr4[i6] = c7588sD0.h[i5] * fD3 * ((float) Math.cos(d));
                fArr5[i6] = c7588sD0.i[i5] * fD3 * ((float) Math.sin(d));
                iArr4[i6] = i5;
                fArr6[i6] = fD2;
                xw2A = xw2;
                iArr5[i6] = (((i5 * 2) + (xw2.d() < 0.3f ? 1 : 0)) * 3) + xw2A.g(0, 3);
                i6++;
                i8++;
                i4 = i9;
                f4 = 0.5f;
            }
            i5++;
        }
        int i10 = i4;
        List listK0 = AbstractC6552oM.k0(AbstractC9316yf3.o(0, i10), B52.b(new C7320rD0(iArr5, 0), C0283Cs0.f0));
        int[] iArr6 = new int[i10];
        Iterator it = listK0.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr6[((Number) it.next()).intValue()] = i11;
            i11++;
        }
        float[] fArr7 = new float[i10];
        Iterator it2 = listK0.iterator();
        int i12 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            iArr = c7588sD0.n;
            fArr = c7588sD0.m;
            fArr2 = c7588sD0.l;
            if (!zHasNext) {
                break;
            }
            int iIntValue = ((Number) it2.next()).intValue();
            fArr2[i12] = fArr4[iIntValue];
            fArr[i12] = fArr5[iIntValue];
            iArr[i12] = iArr4[iIntValue];
            fArr7[i12] = fArr6[iIntValue];
            i12++;
        }
        int[] iArr7 = c7588sD0.p;
        AbstractC0450Ei.s(0, iArr7);
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = iArr5[i13];
            iArr7[i14] = iArr7[i14] + 1;
        }
        int i15 = 0;
        for (int i16 = 0; i16 < 36; i16++) {
            c7588sD0.o[i16] = i15;
            i15 += iArr7[i16];
        }
        int[][] iArr8 = new int[6][];
        for (int i17 = 0; i17 < 6; i17++) {
            ZB0 zb0O = AbstractC9316yf3.o(0, i10);
            ArrayList arrayList = new ArrayList();
            YB0 it3 = zb0O.iterator();
            while (it3.Q) {
                Object next = it3.next();
                if (iArr[((Number) next).intValue()] == i17) {
                    arrayList.add(next);
                }
            }
            iArr8[i17] = AbstractC6552oM.p0(arrayList);
        }
        int i18 = 0;
        int i19 = i10 * 2;
        ArrayList arrayList2 = new ArrayList(i19);
        ArrayList arrayList3 = new ArrayList(i19);
        int i20 = 0;
        while (true) {
            iArr2 = c7588sD0.v;
            int i21 = -1;
            if (i20 >= i) {
                break;
            }
            int size = arrayList2.size();
            int[] iArr9 = c7588sD0.t;
            iArr9[i20] = size;
            int[] iArr10 = iArr8[i20];
            int length = iArr10.length;
            int i22 = i18;
            while (i22 < length) {
                int i23 = iArr10[i22];
                float f5 = Float.MAX_VALUE;
                if (i20 == 0) {
                    iArr2[i23] = i21;
                    iArr3 = iArr10;
                    arrayList2.add(Integer.valueOf(i23));
                    arrayList3.add(Integer.valueOf(i21));
                    i2 = length;
                } else {
                    iArr3 = iArr10;
                    i2 = length;
                    float f6 = Float.MAX_VALUE;
                    float f7 = Float.MAX_VALUE;
                    int i24 = -1;
                    int i25 = -1;
                    for (int i26 : iArr8[i20 - 1]) {
                        float f8 = fArr2[i23] - fArr2[i26];
                        float f9 = fArr[i23] - fArr[i26];
                        float f10 = (f9 * f9) + (f8 * f8);
                        if (f10 < f6) {
                            i25 = i24;
                            f7 = f6;
                            i24 = i26;
                            f6 = f10;
                        } else if (f10 < f7) {
                            i25 = i26;
                            f7 = f10;
                        }
                    }
                    iArr2[i23] = i24;
                    arrayList2.add(Integer.valueOf(i23));
                    arrayList3.add(Integer.valueOf(i24));
                    if (i25 >= 0 && xw2A.d() < 0.45f) {
                        arrayList2.add(Integer.valueOf(i23));
                        arrayList3.add(Integer.valueOf(i25));
                    }
                }
                if (xw2A.d() < 0.3f) {
                    int[] iArr11 = iArr8[i20];
                    float f11 = fArr7[i23] % 6.2831855f;
                    if (f11 < 0.0f) {
                        f11 += 6.2831855f;
                    }
                    int length2 = iArr11.length;
                    fArr3 = fArr;
                    int i27 = 0;
                    int i28 = -1;
                    while (i27 < length2) {
                        int i29 = length2;
                        int i30 = iArr11[i27];
                        if (i30 != i23) {
                            float f12 = fArr7[i30] % 6.2831855f;
                            if (f12 < 0.0f) {
                                f12 += 6.2831855f;
                            }
                            float f13 = f12 - f11;
                            if (f13 <= 0.0f) {
                                f13 += 6.2831855f;
                            }
                            if (f13 < f5) {
                                i28 = i30;
                                f5 = f13;
                            }
                        }
                        i27++;
                        length2 = i29;
                    }
                    i3 = 1;
                    if (i28 >= 0) {
                        arrayList2.add(Integer.valueOf(i23));
                        arrayList3.add(Integer.valueOf(i28));
                    }
                } else {
                    fArr3 = fArr;
                    i3 = 1;
                }
                i22 += i3;
                iArr10 = iArr3;
                length = i2;
                fArr = fArr3;
                i21 = -1;
            }
            c7588sD0.u[i20] = arrayList2.size() - iArr9[i20];
            i20++;
            i = 6;
            i18 = 0;
        }
        c7588sD0.q = arrayList2.size();
        c7588sD0.r = AbstractC6552oM.p0(arrayList2);
        c7588sD0.s = AbstractC6552oM.p0(arrayList3);
        c7588sD0.w = AbstractC6552oM.p0(AbstractC6552oM.l0(AbstractC6820pM.o(AbstractC6552oM.c0(AbstractC0450Ei.P(iArr8[2]), AbstractC0450Ei.P(iArr8[1])), xw2A), 14));
        ArrayList arrayList4 = new ArrayList();
        List listO = AbstractC6820pM.o(AbstractC6552oM.c0(AbstractC0450Ei.P(iArr8[5]), AbstractC6552oM.c0(AbstractC0450Ei.P(iArr8[4]), AbstractC0450Ei.P(iArr8[3]))), xw2A);
        for (int i31 = 0; i31 < 44; i31++) {
            int size2 = arrayList4.size();
            int[] iArr12 = c7588sD0.y;
            iArr12[i31] = size2;
            for (int iIntValue2 = ((Number) listO.get(i31 % listO.size())).intValue(); iIntValue2 >= 0; iIntValue2 = iArr2[iIntValue2]) {
                arrayList4.add(Integer.valueOf(iIntValue2));
            }
            arrayList4.add(-1);
            int size3 = arrayList4.size() - iArr12[i31];
            int[] iArr13 = c7588sD0.z;
            iArr13[i31] = size3;
            c7588sD0.C[i31] = (xw2A.d() * 0.5f) + 0.75f;
            c7588sD0.B[i31] = ((iArr13[i31] - 1) + 1.5f) * xw2A.d();
        }
        c7588sD0.A = AbstractC6552oM.p0(arrayList4);
        return c7588sD0;
    }

    public static String b(int i, String str) {
        return e("var f=find(" + i + "," + c(str) + ");if(!f.el)return {ok:false,why:f.why};var el=f.el;if(el.disabled)return {ok:false,why:'disabled'};try{el.scrollIntoView({block:'center'});}catch(e){}el.click();return {ok:true};");
    }

    public static String c(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt == '\\') {
                sb.append("\\\\");
            } else if (cCharAt == '\n') {
                sb.append("\\n");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\t') {
                sb.append("\\t");
            } else if (cCharAt == '<' || cCharAt < ' ' || cCharAt == 8232 || cCharAt == 8233 || cCharAt == 127) {
                sb.append("\\u");
                Qg3.g(16);
                sb.append(AbstractC5868ln2.U(Integer.toString(cCharAt, 16), 4, '0'));
            } else {
                sb.append(cCharAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static void d(InterfaceC0555Fi0 interfaceC0555Fi0, M m, M m2) {
        try {
            AbstractC7797t03.h(AbstractC3162bg3.d(AbstractC3162bg3.a(m2, interfaceC0555Fi0, m)), UG2.a, null);
        } catch (Throwable th) {
            m2.l(new NU1(th));
            throw th;
        }
    }

    public static String e(String str) {
        return AbstractC6079mb1.e("(function(){try{\nvar W=window,D=document;\nif(!W.__mayaPage||!W.__mayaIds){W.__mayaPage=Date.now().toString(36)+Math.random().toString(36).slice(2,8);W.__mayaNext=1;W.__mayaEls={};W.__mayaIds=new WeakMap();}\nfunction T(s,n){s=(s==null?'':String(s)).replace(/\\s+/g,' ').trim();return n&&s.length>n?s.slice(0,n):s;}\nfunction A(el,k){var v=el.getAttribute?el.getAttribute(k):null;return v==null?'':String(v);}\nfunction vis(el){try{if(!el.getClientRects||el.getClientRects().length===0)return false;var s=W.getComputedStyle(el);if(s.visibility==='hidden'||s.display==='none'||parseFloat(s.opacity)===0)return false;var r=el.getBoundingClientRect();return r.width>1&&r.height>1;}catch(e){return false;}}\nfunction byIds(ids){var o=[];ids.split(/\\s+/).forEach(function(i){var e=i?D.getElementById(i):null;if(e)o.push(e.innerText||e.textContent||'');});return o.join(' ');}\nfunction lab(el){var t=A(el,'aria-labelledby');if(t){t=T(byIds(t),120);if(t)return t;}t=T(A(el,'aria-label'),120);if(t)return t;if(el.labels&&el.labels.length){t=T(el.labels[0].innerText||el.labels[0].textContent,120);if(t)return t;}t=T(A(el,'title'),120);if(t)return t;var p=el.parentElement,h=0;while(p&&h<3){t=T(p.innerText,200);if(t&&t.length<=80)return t;p=p.parentElement;h++;}return '';}\nfunction idOf(el){var id=W.__mayaIds.get(el);if(!id){id=W.__mayaNext++;W.__mayaIds.set(el,id);}W.__mayaEls[id]=el;return id;}\nfunction typ(el){var tg=el.tagName.toLowerCase(),t=A(el,'type').toLowerCase();if(tg==='input')return t||'text';if(tg==='button')return t||'submit';return t;}\nfunction desc(el,full){var tg=el.tagName.toLowerCase(),ty=typ(el),role=A(el,'role').toLowerCase(),ce=el.isContentEditable&&tg!=='input'&&tg!=='textarea',o={};\no.id=idOf(el);o.tag=ce?'editable':tg;o.type=ty;o.role=role;o.label=lab(el);\nvar txt='';if(tg==='input'&&(ty==='submit'||ty==='button'||ty==='reset'||ty==='image'))txt=el.value||A(el,'alt');else if(!ce&&tg!=='input'&&tg!=='textarea'&&tg!=='select')txt=el.innerText||el.textContent||'';\nif(!T(txt)&&el.querySelector){var im=el.querySelector('img[alt]');if(im)txt=A(im,'alt');}\no.text=T(txt,100);o.placeholder=T(A(el,'placeholder'),100);o.name=T(A(el,'name'),80);o.hid=T(el.id,80);o.ac=T(A(el,'autocomplete'),60).toLowerCase();o.im=T(A(el,'inputmode'),20).toLowerCase();\no.value='';o.filled=false;o.checked=null;o.sel=-1;o.optEmpty=true;o.options=[];\nif(tg==='select'){o.sel=el.selectedIndex;var op=el.options[el.selectedIndex];o.optEmpty=op?op.value==='':true;var n=full?400:60;for(var i=0;i<el.options.length&&i<n;i++)o.options.push(T(el.options[i].text,50));}\nelse if(ty==='checkbox'||ty==='radio'){if(tg==='input')o.checked=!!el.checked;}\nelse if(role==='checkbox'||role==='radio'||role==='switch'){o.checked=A(el,'aria-checked')==='true';}\nif(tg==='input'&&ty!=='checkbox'&&ty!=='radio'||tg==='textarea'){o.filled=!!el.value;o.value=ty==='password'?'':T(el.value,200);}\nelse if(ce){o.value=T(el.innerText,200);o.filled=!!o.value;}\no.required=!!el.required||A(el,'aria-required')==='true';o.disabled=!!el.disabled||A(el,'aria-disabled')==='true';o.readonly=!!el.readOnly;\no.maxlength=(typeof el.maxLength==='number')?el.maxLength:-1;\no.form=el.form?Array.prototype.indexOf.call(D.forms,el.form):-1;\no.submit=(tg==='button'&&ty==='submit'&&!!el.form)||(tg==='input'&&(ty==='submit'||ty==='image'));\no.href=tg==='a'?T(el.href,200):'';\no.visible=vis(el)||((ty==='checkbox'||ty==='radio')&&!!el.labels&&el.labels.length>0&&vis(el.labels[0]));\nreturn o;}\nfunction find(id,page){if(W.__mayaPage!==page)return {why:'stale'};var el=W.__mayaEls?W.__mayaEls[id]:null;if(!el||!D.contains(el))return {why:'missing'};return {el:el};}\n", str, "}catch(e){return {error:String(e&&e.message||e)};}})()");
    }
}
