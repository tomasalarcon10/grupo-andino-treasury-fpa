// Generated from the project specification: entities, fields, modules and KPIs drive every screen.
import { Brand, EntityMeta, Kpi, ModuleMeta } from './types';

export const BRAND: Brand = {
  "title": "Tesorería Andina",
  "tagline": "Tesorería y FP&A del Grupo Andino: presupuesto, caja a 13 semanas, pagos con doble firma, deuda y coberturas.",
  "context": "Holding con cinco filiales (alimentos, logística, retail, inmobiliaria y una comercializadora que importa en dólares). Antes: Excel por filial, pagos aprobados por chat y un covenant roto sin que la matriz lo supiera. Ahora: el grupo consolidado en una sola plataforma.",
  "color": "#264653",
  "accent": "#E76F51"
};

export const MODULES: ModuleMeta[] = [
  {
    "key": "presupuesto",
    "name": "Filiales y presupuesto",
    "desc": "Presupuesto por versiones, ejecución real mensual, variaciones y EBITDA consolidado.",
    "root": "Filial"
  },
  {
    "key": "caja",
    "name": "Caja a 13 semanas",
    "desc": "Cuentas bancarias, flujos semanales con probabilidad, semana crítica y préstamos entre filiales.",
    "root": "ProyeccionCaja"
  },
  {
    "key": "pagos",
    "name": "Pagos a proveedores",
    "desc": "Proveedores, facturas por pagar, lotes con doble aprobación y DPO.",
    "root": "Proveedor"
  },
  {
    "key": "deuda",
    "name": "Deuda y covenants",
    "desc": "Créditos bancarios, plan de pagos, costo ponderado y covenants trimestrales.",
    "root": "CreditoBancario"
  },
  {
    "key": "coberturas",
    "name": "Coberturas cambiarias",
    "desc": "Exposiciones en dólares, forwards, valoración diaria y ahorro frente a no cubrir.",
    "root": "Exposicion"
  }
];

export const ENTITIES: EntityMeta[] = [
  {
    "name": "Filial",
    "plural": "filiales",
    "label": "Filial",
    "parent": null,
    "module": "presupuesto",
    "title": "nombre",
    "children": [
      "Presupuesto",
      "ProyeccionCaja",
      "CuentaBancaria",
      "PrestamoIntercompania",
      "CreditoBancario",
      "Exposicion"
    ],
    "fields": [
      {
        "name": "nombre",
        "label": "Nombre",
        "type": "S"
      },
      {
        "name": "nit",
        "label": "NIT",
        "type": "S"
      },
      {
        "name": "logo",
        "label": "Logo",
        "type": "IMG"
      },
      {
        "name": "sector",
        "label": "Sector",
        "type": "E",
        "options": [
          "alimentos",
          "logística",
          "retail",
          "inmobiliaria",
          "comercializadora"
        ]
      },
      {
        "name": "monedaFuncional",
        "label": "Moneda funcional",
        "type": "E",
        "options": [
          "COP",
          "USD"
        ]
      },
      {
        "name": "gerenteFinanciero",
        "label": "Gerente financiero",
        "type": "S"
      },
      {
        "name": "cajaMinima",
        "label": "Caja mínima de seguridad",
        "type": "M"
      }
    ]
  },
  {
    "name": "Presupuesto",
    "plural": "presupuestos",
    "label": "Presupuesto",
    "parent": "Filial",
    "module": "presupuesto",
    "title": "anio",
    "children": [
      "LineaPresupuesto"
    ],
    "fields": [
      {
        "name": "anio",
        "label": "Año",
        "type": "I"
      },
      {
        "name": "numeroVersion",
        "label": "Versión",
        "type": "I"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "aprobado",
          "borrador",
          "en revisión"
        ]
      },
      {
        "name": "notas",
        "label": "Notas",
        "type": "T"
      }
    ]
  },
  {
    "name": "LineaPresupuesto",
    "plural": "lineas-presupuesto",
    "label": "Línea de presupuesto",
    "parent": "Presupuesto",
    "module": "presupuesto",
    "title": "cuenta",
    "children": [
      "EjecucionMensual"
    ],
    "fields": [
      {
        "name": "cuenta",
        "label": "Cuenta",
        "type": "S"
      },
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "ingreso",
          "costo",
          "gasto"
        ]
      },
      {
        "name": "centroCosto",
        "label": "Centro de costo",
        "type": "S"
      },
      {
        "name": "valorMensual",
        "label": "Valor por mes",
        "type": "M"
      }
    ]
  },
  {
    "name": "EjecucionMensual",
    "plural": "ejecuciones",
    "label": "Ejecución mensual",
    "parent": "LineaPresupuesto",
    "module": "presupuesto",
    "title": "mes",
    "children": [],
    "fields": [
      {
        "name": "mes",
        "label": "Mes",
        "type": "I"
      },
      {
        "name": "valorReal",
        "label": "Valor real",
        "type": "M"
      },
      {
        "name": "justificacion",
        "label": "Justificación del gerente",
        "type": "T"
      }
    ]
  },
  {
    "name": "ProyeccionCaja",
    "plural": "proyecciones",
    "label": "Proyección de caja",
    "parent": "Filial",
    "module": "caja",
    "title": "semanaInicio",
    "children": [
      "FlujoCaja"
    ],
    "fields": [
      {
        "name": "semanaInicio",
        "label": "Semana de inicio",
        "type": "D"
      },
      {
        "name": "alerta",
        "label": "Alerta de caja mínima",
        "type": "B"
      },
      {
        "name": "observacion",
        "label": "Observación",
        "type": "S"
      }
    ]
  },
  {
    "name": "FlujoCaja",
    "plural": "flujos-caja",
    "label": "Flujo de caja",
    "parent": "ProyeccionCaja",
    "module": "caja",
    "title": "tipo",
    "children": [],
    "fields": [
      {
        "name": "tipo",
        "label": "Tipo",
        "type": "E",
        "options": [
          "cobro de cliente",
          "pago a proveedor",
          "nómina",
          "impuestos",
          "servicio de deuda"
        ]
      },
      {
        "name": "semana",
        "label": "Semana (1-13)",
        "type": "I"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "probabilidad",
        "label": "Probabilidad",
        "type": "R"
      }
    ]
  },
  {
    "name": "CuentaBancaria",
    "plural": "cuentas-bancarias",
    "label": "Cuenta bancaria",
    "parent": "Filial",
    "module": "caja",
    "title": "numero",
    "children": [],
    "fields": [
      {
        "name": "banco",
        "label": "Banco",
        "type": "S"
      },
      {
        "name": "numero",
        "label": "Número",
        "type": "S"
      },
      {
        "name": "moneda",
        "label": "Moneda",
        "type": "E",
        "options": [
          "COP",
          "USD"
        ]
      },
      {
        "name": "saldo",
        "label": "Saldo",
        "type": "M"
      },
      {
        "name": "logoBanco",
        "label": "Logo del banco",
        "type": "IMG"
      }
    ]
  },
  {
    "name": "PrestamoIntercompania",
    "plural": "prestamos-intercompania",
    "label": "Préstamo entre filiales",
    "parent": "Filial",
    "module": "caja",
    "title": "filialOtorgante",
    "children": [],
    "fields": [
      {
        "name": "filialOtorgante",
        "label": "Filial que presta",
        "type": "S"
      },
      {
        "name": "monto",
        "label": "Monto",
        "type": "M"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "tasa",
        "label": "Tasa",
        "type": "R"
      },
      {
        "name": "aprobadoTesoreria",
        "label": "Aprobado por la tesorería central",
        "type": "B"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "propuesto",
          "aprobado",
          "desembolsado",
          "pagado"
        ]
      }
    ]
  },
  {
    "name": "Proveedor",
    "plural": "proveedores",
    "label": "Proveedor",
    "parent": null,
    "module": "pagos",
    "title": "razonSocial",
    "children": [
      "FacturaPorPagar"
    ],
    "fields": [
      {
        "name": "razonSocial",
        "label": "Razón social",
        "type": "S"
      },
      {
        "name": "nit",
        "label": "NIT",
        "type": "S"
      },
      {
        "name": "logo",
        "label": "Logo",
        "type": "IMG"
      },
      {
        "name": "banco",
        "label": "Banco",
        "type": "S"
      },
      {
        "name": "cuentaBancaria",
        "label": "Cuenta registrada",
        "type": "S"
      },
      {
        "name": "fechaCambioCuenta",
        "label": "Último cambio de cuenta",
        "type": "D"
      },
      {
        "name": "condicionPagoDias",
        "label": "Condición de pago (días)",
        "type": "I"
      },
      {
        "name": "calificacion",
        "label": "Calificación",
        "type": "E",
        "options": [
          "A",
          "B",
          "C"
        ]
      }
    ]
  },
  {
    "name": "FacturaPorPagar",
    "plural": "facturas-por-pagar",
    "label": "Factura por pagar",
    "parent": "Proveedor",
    "module": "pagos",
    "title": "numero",
    "children": [],
    "fields": [
      {
        "name": "numero",
        "label": "Número",
        "type": "S"
      },
      {
        "name": "filial",
        "label": "Filial",
        "type": "E",
        "options": [
          "Andino Alimentos",
          "Andino Logística",
          "Andino Retail",
          "Andino Inmobiliaria",
          "Andino Comercializadora"
        ]
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "M"
      },
      {
        "name": "vencimiento",
        "label": "Vencimiento",
        "type": "D"
      },
      {
        "name": "fechaPago",
        "label": "Fecha de pago",
        "type": "D"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "pagada",
          "pendiente",
          "en lote"
        ]
      },
      {
        "name": "lote",
        "label": "Lote",
        "type": "S"
      }
    ]
  },
  {
    "name": "LotePago",
    "plural": "lotes-pago",
    "label": "Lote de pago",
    "parent": null,
    "module": "pagos",
    "title": "codigo",
    "children": [
      "AprobacionLote"
    ],
    "fields": [
      {
        "name": "codigo",
        "label": "Código",
        "type": "S"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "valorTotal",
        "label": "Valor total",
        "type": "M"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "pagado",
          "aprobado",
          "borrador"
        ]
      },
      {
        "name": "soporte",
        "label": "Soporte",
        "type": "IMG"
      }
    ]
  },
  {
    "name": "AprobacionLote",
    "plural": "aprobaciones",
    "label": "Aprobación",
    "parent": "LotePago",
    "module": "pagos",
    "title": "aprobador",
    "children": [],
    "fields": [
      {
        "name": "aprobador",
        "label": "Aprobador",
        "type": "S"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "TS"
      },
      {
        "name": "decision",
        "label": "Decisión",
        "type": "E",
        "options": [
          "aprobado",
          "rechazado"
        ]
      }
    ]
  },
  {
    "name": "CreditoBancario",
    "plural": "creditos-bancarios",
    "label": "Crédito bancario",
    "parent": "Filial",
    "module": "deuda",
    "title": "entidad",
    "children": [
      "CuotaDeuda",
      "CovenantDeuda"
    ],
    "fields": [
      {
        "name": "entidad",
        "label": "Entidad",
        "type": "S"
      },
      {
        "name": "monto",
        "label": "Monto",
        "type": "M"
      },
      {
        "name": "tipoTasa",
        "label": "Tipo de tasa",
        "type": "E",
        "options": [
          "IBR + spread",
          "fija"
        ]
      },
      {
        "name": "spread",
        "label": "Spread",
        "type": "R"
      },
      {
        "name": "tasaFija",
        "label": "Tasa fija",
        "type": "R"
      },
      {
        "name": "plazoMeses",
        "label": "Plazo (meses)",
        "type": "I"
      },
      {
        "name": "amortizacion",
        "label": "Amortización",
        "type": "E",
        "options": [
          "francesa",
          "bullet",
          "capital constante"
        ]
      },
      {
        "name": "soporte",
        "label": "Pagaré",
        "type": "IMG"
      }
    ]
  },
  {
    "name": "CuotaDeuda",
    "plural": "cuotas-deuda",
    "label": "Cuota",
    "parent": "CreditoBancario",
    "module": "deuda",
    "title": "numero",
    "children": [],
    "fields": [
      {
        "name": "numero",
        "label": "Número",
        "type": "I"
      },
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "capital",
        "label": "Capital",
        "type": "M"
      },
      {
        "name": "interes",
        "label": "Interés",
        "type": "M"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "pagada",
          "pendiente"
        ]
      }
    ]
  },
  {
    "name": "CovenantDeuda",
    "plural": "covenants",
    "label": "Covenant",
    "parent": "CreditoBancario",
    "module": "deuda",
    "title": "indicador",
    "children": [
      "MedicionCovenantDeuda"
    ],
    "fields": [
      {
        "name": "indicador",
        "label": "Indicador",
        "type": "E",
        "options": [
          "deuda neta / EBITDA",
          "cobertura de intereses"
        ]
      },
      {
        "name": "limite",
        "label": "Límite",
        "type": "N"
      },
      {
        "name": "tipoLimite",
        "label": "Tipo de límite",
        "type": "E",
        "options": [
          "máximo",
          "mínimo"
        ]
      }
    ]
  },
  {
    "name": "MedicionCovenantDeuda",
    "plural": "mediciones",
    "label": "Medición trimestral",
    "parent": "CovenantDeuda",
    "module": "deuda",
    "title": "trimestre",
    "children": [],
    "fields": [
      {
        "name": "trimestre",
        "label": "Trimestre",
        "type": "S"
      },
      {
        "name": "valor",
        "label": "Valor",
        "type": "N"
      },
      {
        "name": "cumple",
        "label": "Cumple",
        "type": "B"
      },
      {
        "name": "alertaTemprana",
        "label": "Alerta temprana",
        "type": "B"
      }
    ]
  },
  {
    "name": "Exposicion",
    "plural": "exposiciones",
    "label": "Exposición en USD",
    "parent": "Filial",
    "module": "coberturas",
    "title": "descripcion",
    "children": [
      "Forward"
    ],
    "fields": [
      {
        "name": "descripcion",
        "label": "Descripción",
        "type": "S"
      },
      {
        "name": "proveedorExterior",
        "label": "Proveedor del exterior",
        "type": "S"
      },
      {
        "name": "valorUsd",
        "label": "Valor (USD)",
        "type": "N"
      },
      {
        "name": "fechaPago",
        "label": "Fecha de pago",
        "type": "D"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "abierta",
          "pagada"
        ]
      }
    ]
  },
  {
    "name": "Forward",
    "plural": "forwards",
    "label": "Forward",
    "parent": "Exposicion",
    "module": "coberturas",
    "title": "banco",
    "children": [
      "ValoracionForward"
    ],
    "fields": [
      {
        "name": "banco",
        "label": "Banco",
        "type": "S"
      },
      {
        "name": "nominalUsd",
        "label": "Nominal (USD)",
        "type": "N"
      },
      {
        "name": "tasaPactada",
        "label": "Tasa pactada (COP/USD)",
        "type": "N"
      },
      {
        "name": "fechaVencimiento",
        "label": "Fecha de vencimiento",
        "type": "D"
      },
      {
        "name": "estado",
        "label": "Estado",
        "type": "E",
        "options": [
          "activo",
          "liquidado"
        ]
      },
      {
        "name": "logoBanco",
        "label": "Logo del banco",
        "type": "IMG"
      }
    ]
  },
  {
    "name": "ValoracionForward",
    "plural": "valoraciones-forward",
    "label": "Valoración diaria",
    "parent": "Forward",
    "module": "coberturas",
    "title": "fecha",
    "children": [],
    "fields": [
      {
        "name": "fecha",
        "label": "Fecha",
        "type": "D"
      },
      {
        "name": "trm",
        "label": "TRM",
        "type": "N"
      },
      {
        "name": "valorMercado",
        "label": "Valor a mercado (COP)",
        "type": "M"
      }
    ]
  }
];

export const KPIS: Kpi[] = [
  {
    "label": "Filiales",
    "entity": "Filial",
    "agg": "count"
  },
  {
    "label": "Caja en bancos",
    "entity": "CuentaBancaria",
    "field": "saldo",
    "agg": "sum",
    "money": true
  },
  {
    "label": "Deuda bancaria",
    "entity": "CreditoBancario",
    "field": "monto",
    "agg": "sum",
    "money": true
  },
  {
    "label": "Exposición en USD",
    "entity": "Exposicion",
    "field": "valorUsd",
    "agg": "sum"
  }
];
