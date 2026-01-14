/*
 * Copyright (C) 2026 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
import { importProvidersFrom } from '@angular/core';
import { Meta, moduleMetadata, StoryObj, applicationConfig } from '@storybook/angular';

import { GmdRadioComponent } from './gmd-radio.component';
import { GraviteeMarkdownEditorModule } from '../../gravitee-markdown-editor/gravitee-markdown-editor.module';
import { GraviteeMarkdownViewerModule } from '../../gravitee-markdown-viewer/gravitee-markdown-viewer.module';

export default {
  title: 'Gravitee Markdown/Components/Radio',
  component: GmdRadioComponent,
  parameters: {
    layout: 'centered',
  },
  decorators: [
    moduleMetadata({
      imports: [GmdRadioComponent, GraviteeMarkdownViewerModule],
    }),
    applicationConfig({
      providers: [importProvidersFrom(GraviteeMarkdownEditorModule.forRoot({ theme: 'vs', baseUrl: '.' }))],
    }),
  ],
} as Meta<GmdRadioComponent>;

export const Basic: StoryObj<GmdRadioComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px;">
        <gmd-radio name="basic" label="Basic Radio Group" options="Option 1,Option 2,Option 3"></gmd-radio>
      </div>
    `,
  }),
};

export const Required: StoryObj<GmdRadioComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px;">
        <gmd-radio name="required" label="Required Radio Group" required="true" options="Option 1,Option 2,Option 3"></gmd-radio>
      </div>
    `,
  }),
};

export const WithJsonOptions: StoryObj<GmdRadioComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px;">
        <gmd-radio name="json" label="Radio with JSON Options" options='["Small","Medium","Large","Extra Large"]'></gmd-radio>
      </div>
    `,
  }),
};

export const CommonUseCases: StoryObj<GmdRadioComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px; display: flex; flex-direction: column; gap: 24px;">
        <gmd-radio name="plan" label="Plan" required="true" options="Basic,Professional,Enterprise"></gmd-radio>
        <gmd-radio name="size" label="Size" required="true" options='["Small","Medium","Large"]'></gmd-radio>
        <gmd-radio name="frequency" label="Billing Frequency" required="true" options="Monthly,Quarterly,Yearly"></gmd-radio>
      </div>
    `,
  }),
};

export const WithFieldKey: StoryObj<GmdRadioComponent> = {
  render: () => ({
    template: `
      <div style="width: 400px; display: flex; flex-direction: column; gap: 24px;">
        <gmd-radio 
          name="plan" 
          label="Plan" 
          fieldKey="plan" 
          required="true" 
          options="Basic,Professional,Enterprise">
        </gmd-radio>
        <gmd-radio 
          name="frequency" 
          label="Billing Frequency" 
          fieldKey="billingFrequency" 
          required="true" 
          options='["Monthly","Quarterly","Yearly"]'>
        </gmd-radio>
      </div>
    `,
  }),
  parameters: {
    docs: {
      description: {
        story: 'Radio button groups configured with field keys. These fields emit validation events for form state aggregation.',
      },
    },
  },
};

export const InMarkdownViewer: StoryObj = {
  render: () => ({
    template: `
      <div style="width: 600px;">
        <gmd-viewer [content]="content"></gmd-viewer>
      </div>
    `,
    props: {
      content: `# Radio Examples

<gmd-radio name="plan" label="Plan" required="true" options="Basic,Professional,Enterprise"></gmd-radio>

<gmd-radio name="size" label="Size" options='["Small","Medium","Large"]'></gmd-radio>

<gmd-radio name="frequency" label="Billing Frequency" required="true" options="Monthly,Quarterly,Yearly"></gmd-radio>
`,
    },
  }),
  parameters: {
    docs: {
      description: {
        story: 'Radio button groups rendered within the GMD viewer, showing how they appear in actual markdown content.',
      },
    },
  },
};
