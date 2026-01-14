# Select Component

Dropdown select input with label, validation, and error display. It is designed for GMD forms and can emit field state when `fieldKey` is provided.

## Usage

### Basic

```html
<gmd-select name="plan" label="Plan" options="Basic,Pro,Enterprise"></gmd-select>
```

### Required

```html
<gmd-select name="country" label="Country" required="true" options="US,CA,UK"></gmd-select>
```

### Field key for form state

```html
<gmd-select name="plan" label="Plan" fieldKey="plan" required="true" options="Basic,Pro,Enterprise"></gmd-select>
```

## Properties

| Property | Type | Default | Description |
| --- | --- | --- | --- |
| `fieldKey` | `string \| undefined` | `undefined` | Key used to emit form state events. |
| `name` | `string` | `''` | Select name and id. |
| `label` | `string \| undefined` | `undefined` | Label shown above the select. |
| `value` | `string \| undefined` | `undefined` | Initial value. |
| `required` | `boolean` | `false` | Marks the field as required. |
| `options` | `string` | `''` | Comma-separated values or JSON array string. |
| `disabled` | `boolean` | `false` | Disables the select. |

## Options format

- Comma-separated: `"Basic,Pro,Enterprise"`
- JSON array: `'["Basic","Pro","Enterprise"]'`

## Theming tokens

| Token | CSS Variable | Default |
| --- | --- | --- |
| `label-text-size` | `--gmd-select-label-text-size` | `0.875rem` |
| `label-text-weight` | `--gmd-select-label-text-weight` | `500` |
| `label-text-color` | `--gmd-select-label-text-color` | `inherit` |
| `required-text-color` | `--gmd-select-required-text-color` | `var(--gmd-error, #d32f2f)` |
| `field-text-size` | `--gmd-select-field-text-size` | `1rem` |
| `field-text-color` | `--gmd-select-field-text-color` | `inherit` |
| `field-border-width` | `--gmd-select-field-border-width` | `1px` |
| `field-border-color` | `--gmd-select-field-border-color` | `var(--gmd-border, <theme outline>)` |
| `field-border-radius` | `--gmd-select-field-border-radius` | `<theme container-shape>` |
| `field-background-color` | `--gmd-select-field-background-color` | `#ffffff` |
| `field-focus-border-color` | `--gmd-select-field-focus-border-color` | `var(--gmd-primary, <theme primary>)` |
| `field-disabled-background-color` | `--gmd-select-field-disabled-background-color` | `var(--gmd-disabled-bg, #f5f5f5)` |
| `error-text-color` | `--gmd-select-error-text-color` | `var(--gmd-error, #d32f2f)` |
| `error-text-size` | `--gmd-select-error-text-size` | `0.8125rem` |

### SCSS override example

```scss
@use '@gravitee/gravitee-markdown' as gmd;

.my-scope {
  @include gmd.select-overrides((
    field-border-color: #94a3b8,
    field-focus-border-color: #2563eb,
    error-text-color: #dc2626,
  ));
}
```
